"use strict";

const $ = (selector) => document.querySelector(selector);
const canvas = $("#canvas");
const ctx = canvas.getContext("2d");
const status = $("#status");
const mode = new URLSearchParams(location.search).get("view") || "editor";
let state = {revision: 0, objects: [], background: null};
let liveFrame = null;
let image = null;
let imageSource = null;
let tool = "select";
let selected = -1;
let gesture = null;
let history = [];
let busy = false;
let stream = null;
let cameraTimer = null;
let suggestions = null;
let suggestionRevision = null;

$("#camera-view").hidden = mode !== "camera";
$("#editor-view").hidden = mode === "camera";
if (mode === "display") {
  $("#tools").hidden = true;
  $("#help").hidden = true;
}

function message(text, isError = false) {
  status.textContent = text;
  status.style.color = isError ? "#ffb5af" : "#ded8ff";
}

async function request(path, data) {
  const response = await fetch(path, data === undefined ? {cache: "no-store"} : {
    method: "POST",
    headers: {"Content-Type": "application/json"},
    body: JSON.stringify(data),
  });
  if (!response.ok) {
    let detail = `Request failed (${response.status})`;
    try { detail = (await response.json()).error || detail; } catch (_) { /* use HTTP status */ }
    throw new Error(detail);
  }
  return response.json();
}

function copy(value) { return JSON.parse(JSON.stringify(value)); }

async function refresh() {
  if (busy || gesture) return;
  try {
    const [next, live] = await Promise.all([request("/api/state"), request("/api/frame")]);
    if (next.revision !== state.revision) {
      state = next;
      selected = -1;
      history = [];
    }
    liveFrame = live.frame;
    message("Connected");
    render();
  } catch (error) {
    message(`Disconnected: ${error.message}`, true);
  }
}

async function save(next, previous, recordHistory = true) {
  busy = true;
  try {
    await request("/api/state", next);
    next.revision++;
    state = next;
    if (recordHistory) {
      history.push(previous);
      if (history.length > 30) history.shift();
    }
    message("Saved locally");
    return true;
  } catch (error) {
    state = previous;
    message(`Not saved: ${error.message}`, true);
    return false;
  } finally {
    busy = false;
    render();
  }
}

function showBackground(src) {
  if (src !== imageSource) {
    imageSource = src;
    image = null;
    if (src) {
      const loaded = new Image();
      loaded.onload = () => { if (imageSource === src) { image = loaded; render(); } };
      loaded.onerror = () => message("Unable to display the sketch image", true);
      loaded.src = src;
    }
  }
  if (image) {
    const scale = Math.min(canvas.width / image.width, canvas.height / image.height);
    const w = image.width * scale, h = image.height * scale;
    ctx.globalAlpha = 0.62;
    ctx.drawImage(image, (canvas.width - w) / 2, (canvas.height - h) / 2, w, h);
    ctx.globalAlpha = 1;
  }
}

function drawObject(item, highlighted) {
  ctx.strokeStyle = item.color;
  ctx.lineWidth = 4;
  ctx.lineCap = "round";
  ctx.lineJoin = "round";
  ctx.beginPath();
  if (item.type === "pen") {
    item.points.forEach((point, i) => i ? ctx.lineTo(point.x, point.y) : ctx.moveTo(point.x, point.y));
    if (item.points.length === 1) ctx.lineTo(item.points[0].x + 0.1, item.points[0].y);
  } else if (item.type === "rect") {
    ctx.rect(item.x, item.y, item.w, item.h);
  } else if (item.type === "ellipse") {
    ctx.ellipse(item.x + item.w / 2, item.y + item.h / 2,
      Math.abs(item.w / 2), Math.abs(item.h / 2), 0, 0, Math.PI * 2);
  }
  ctx.stroke();
  if (highlighted) {
    const b = bounds(item);
    ctx.setLineDash([6, 5]);
    ctx.strokeStyle = "#ef7a28";
    ctx.lineWidth = 2;
    ctx.strokeRect(b.x - 8, b.y - 8, b.w + 16, b.h + 16);
    ctx.setLineDash([]);
  }
}

function render() {
  if (mode === "camera") return;
  ctx.fillStyle = "#ffffff";
  ctx.fillRect(0, 0, canvas.width, canvas.height);
  showBackground(liveFrame || state.background);
  state.objects.forEach((item, index) => drawObject(item, mode !== "display" && index === selected));
  if (suggestions && mode === "editor") {
    ctx.save();
    ctx.globalAlpha = 0.75;
    ctx.setLineDash([10, 7]);
    suggestions.forEach(item => drawObject({...item, color: "#e54c82"}, false));
    ctx.restore();
  }
  $("#camera-status").textContent = liveFrame
    ? "Live camera preview. Capture on the Moto to save a still."
    : state.background ? "Saved sketch behind your editable marks." : "No camera image yet.";
}

function bounds(item) {
  if (item.type !== "pen") return {
    x: Math.min(item.x, item.x + item.w), y: Math.min(item.y, item.y + item.h),
    w: Math.abs(item.w), h: Math.abs(item.h),
  };
  const xs = item.points.map(p => p.x), ys = item.points.map(p => p.y);
  return {x: Math.min(...xs), y: Math.min(...ys),
    w: Math.max(...xs) - Math.min(...xs), h: Math.max(...ys) - Math.min(...ys)};
}

function point(event) {
  const rect = canvas.getBoundingClientRect();
  return {x: (event.clientX - rect.left) * canvas.width / rect.width,
    y: (event.clientY - rect.top) * canvas.height / rect.height};
}

canvas.addEventListener("pointerdown", event => {
  if (mode !== "editor" || busy) return;
  event.preventDefault();
  canvas.setPointerCapture(event.pointerId);
  const p = point(event), before = copy(state);
  if (tool === "select") {
    selected = -1;
    for (let i = state.objects.length - 1; i >= 0; i--) {
      const b = bounds(state.objects[i]);
      if (p.x >= b.x - 15 && p.x <= b.x + b.w + 15 &&
          p.y >= b.y - 15 && p.y <= b.y + b.h + 15) { selected = i; break; }
    }
    if (selected >= 0) gesture = {start: p, before, original: copy(state.objects[selected])};
  } else {
    const color = $("#color").value;
    state.objects.push(tool === "pen"
      ? {type: "pen", color, points: [p]}
      : {type: tool, color, x: p.x, y: p.y, w: 0, h: 0});
    selected = state.objects.length - 1;
    gesture = {start: p, before};
  }
  render();
});

canvas.addEventListener("pointermove", event => {
  if (!gesture) return;
  const p = point(event), item = state.objects[selected];
  if (tool === "select") {
    const dx = p.x - gesture.start.x, dy = p.y - gesture.start.y;
    if (item.type === "pen") item.points = gesture.original.points.map(q => ({x: q.x + dx, y: q.y + dy}));
    else { item.x = gesture.original.x + dx; item.y = gesture.original.y + dy; }
  } else if (tool === "pen") {
    if (item.points.length < 5000) item.points.push(p);
  } else {
    item.w = p.x - gesture.start.x;
    item.h = p.y - gesture.start.y;
  }
  render();
});

async function finishGesture(cancelled) {
  if (!gesture) return;
  const before = gesture.before;
  gesture = null;
  if (cancelled) { state = before; render(); return; }
  await save(copy(state), before);
}
canvas.addEventListener("pointerup", () => finishGesture(false));
canvas.addEventListener("pointercancel", () => finishGesture(true));

document.querySelectorAll("[data-tool]").forEach(button => button.addEventListener("click", () => {
  tool = button.dataset.tool;
  document.querySelectorAll("[data-tool]").forEach(b => b.classList.toggle("active", b === button));
}));
$("#undo").addEventListener("click", async () => {
  if (busy || !history.length) return;
  const previous = copy(state), next = history.pop();
  next.revision = state.revision;
  selected = -1;
  await save(next, previous, false);
});
$("#delete").addEventListener("click", async () => {
  if (busy || selected < 0) return;
  const before = copy(state), next = copy(state);
  next.objects.splice(selected, 1);
  selected = -1;
  await save(next, before);
});
$("#clear-background").addEventListener("click", async () => {
  if (busy || !state.background) return;
  const before = copy(state), next = copy(state);
  next.background = null;
  await save(next, before);
});

function clearSuggestions() {
  suggestions = null;
  suggestionRevision = null;
  $("#ai-review").hidden = true;
  render();
}

async function prepareSketch(src) {
  const picture = new Image();
  await new Promise((resolve, reject) => {
    picture.onload = resolve;
    picture.onerror = () => reject(new Error("Could not read the saved photo"));
    picture.src = src;
  });
  const temp = document.createElement("canvas");
  temp.width = canvas.width;
  temp.height = canvas.height;
  const context = temp.getContext("2d");
  context.fillStyle = "#fff";
  context.fillRect(0, 0, temp.width, temp.height);
  const scale = Math.min(temp.width / picture.width, temp.height / picture.height);
  const width = picture.width * scale, height = picture.height * scale;
  context.drawImage(picture, (temp.width - width) / 2, (temp.height - height) / 2, width, height);
  return temp.toDataURL("image/jpeg", 0.85);
}

$("#analyze").addEventListener("click", async () => {
  if (busy) return;
  try {
    const current = await request("/api/state");
    if (!current.background) {
      $("#ai-status").textContent = "Capture or upload a sketch photo first.";
      return;
    }
    if (!window.confirm(
      "Send the saved sketch photo to OpenAI for shape suggestions? " +
      "This may incur API charges. Do not send sensitive material. " +
      "The live camera and existing editable marks are not sent."
    )) return;
    clearSuggestions();
    $("#analyze").disabled = true;
    $("#ai-status").textContent = "Analyzing the saved photo…";
    const result = await request("/api/analyze", {image: await prepareSketch(current.background)});
    const latest = await request("/api/state");
    if (latest.revision !== current.revision) {
      $("#ai-status").textContent = "The design changed during analysis. Analyze the current photo again.";
      return;
    }
    if (!result.objects.length) {
      $("#ai-status").textContent = "No shapes found. Try a clearer photo or trace manually.";
      return;
    }
    state = latest;
    suggestions = result.objects;
    suggestionRevision = latest.revision;
    $("#ai-summary").textContent = `${suggestions.length} suggested shapes.`;
    $("#ai-review").hidden = false;
    $("#ai-status").textContent = "Suggestions are not saved until you choose Add shapes.";
    render();
  } catch (error) {
    $("#ai-status").textContent = `Analysis failed: ${error.message}`;
  } finally {
    $("#analyze").disabled = false;
  }
});

$("#apply-suggestions").addEventListener("click", async () => {
  if (!suggestions || busy) return;
  try {
    const current = await request("/api/state");
    if (current.revision !== suggestionRevision) {
      clearSuggestions();
      $("#ai-status").textContent = "The design changed. Analyze the current photo again.";
      return;
    }
    const next = copy(current);
    next.objects.push(...copy(suggestions));
    if (await save(next, current)) {
      clearSuggestions();
      $("#ai-status").textContent = "Shapes added. You can move them or use Undo.";
    } else {
      $("#ai-status").textContent = "Shapes were not saved. Check the connection and try again.";
    }
  } catch (error) {
    $("#ai-status").textContent = `Could not add shapes: ${error.message}`;
  }
});
$("#discard-suggestions").addEventListener("click", () => {
  clearSuggestions();
  $("#ai-status").textContent = "Suggestions discarded.";
});

async function savePhoto(src) {
  const current = await request("/api/state");
  const next = copy(current);
  next.background = src;
  await save(next, current);
}

function cameraFrame() {
  const video = $("#camera");
  if (!video.videoWidth || !video.videoHeight) throw new Error("Camera is not ready");
  const temp = document.createElement("canvas");
  const scale = Math.min(1, 960 / video.videoWidth);
  temp.width = Math.round(video.videoWidth * scale);
  temp.height = Math.round(video.videoHeight * scale);
  temp.getContext("2d").drawImage(video, 0, 0, temp.width, temp.height);
  return temp.toDataURL("image/jpeg", 0.72);
}

async function publishFrame() {
  if (!stream) return;
  try { await request("/api/frame", {frame: cameraFrame()}); }
  catch (error) { message(`Camera sharing failed: ${error.message}`, true); }
}

$("#start-camera").addEventListener("click", async () => {
  try {
    stream = await navigator.mediaDevices.getUserMedia({video: {facingMode: {ideal: "environment"}}, audio: false});
    $("#camera").srcObject = stream;
    $("#start-camera").disabled = true;
    $("#stop-camera").disabled = false;
    $("#capture").disabled = false;
    cameraTimer = setInterval(publishFrame, 1200);
    message("Camera sharing locally");
  } catch (error) { message(`Camera unavailable: ${error.message}`, true); }
});
$("#capture").addEventListener("click", async () => {
  try { await savePhoto(cameraFrame()); }
  catch (error) { message(`Capture failed: ${error.message}`, true); }
});
$("#stop-camera").addEventListener("click", async () => {
  clearInterval(cameraTimer);
  if (stream) stream.getTracks().forEach(track => track.stop());
  stream = null;
  $("#camera").srcObject = null;
  $("#start-camera").disabled = false;
  $("#stop-camera").disabled = true;
  $("#capture").disabled = true;
  try { await request("/api/frame", {frame: null}); message("Camera stopped"); }
  catch (error) { message(`Could not clear live preview: ${error.message}`, true); }
});
$("#upload").addEventListener("change", async event => {
  const file = event.target.files[0];
  if (!file) return;
  try {
    const bitmap = await createImageBitmap(file);
    const temp = document.createElement("canvas");
    const scale = Math.min(1, 1600 / Math.max(bitmap.width, bitmap.height));
    temp.width = Math.round(bitmap.width * scale);
    temp.height = Math.round(bitmap.height * scale);
    temp.getContext("2d").drawImage(bitmap, 0, 0, temp.width, temp.height);
    bitmap.close();
    await savePhoto(temp.toDataURL("image/jpeg", 0.85));
  } catch (error) { message(`Photo could not be loaded: ${error.message}`, true); }
  event.target.value = "";
});

refresh();
setInterval(refresh, 1500);
