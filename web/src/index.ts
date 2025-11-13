const img = document.getElementById("frame") as HTMLImageElement;
const stats = document.getElementById("stats") as HTMLDivElement;

function loadSample() {
  // A tiny transparent PNG as placeholder; replace with a real processed frame
  img.src =
    "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAIAAAACCAQAAABWESUoAAAADElEQVR42mP8z8AARgAEWwJd1bJ+4wAAAABJRU5ErkJggg==";
  updateStats(1280, 720, 30);
}

function updateStats(width: number, height: number, fps: number) {
  stats.textContent = `Resolution: ${width}x${height} | FPS: ${fps.toFixed(0)}`;
}

loadSample();


