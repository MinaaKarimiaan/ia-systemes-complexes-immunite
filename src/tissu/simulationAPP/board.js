const canvas = document.getElementById("grid");
const ctx = canvas.getContext("2d");
const details = document.getElementById("details");
const palette = getComputedStyle(document.documentElement);

let board;
let hoveredCell = null;

// L’instantané sert aussi à redessiner la grille au survol ou au redimensionnement de la fenêtre.
export function showBoard(snapshot) {
  board = snapshot;
  draw();
}

function draw() {
  if (!board) return;
  const w = canvas.width / board.width;
  const h = canvas.height / board.height;

  ctx.fillStyle = palette.getPropertyValue("--healthy");
  ctx.fillRect(0, 0, canvas.width, canvas.height);
  drawTiles("infected", w, h);
  drawTiles("cleared", w, h);
  drawTiles("protectedTiles", w, h);
  drawGrid(w, h);
  drawAgents("bCells", w, h);
  drawAgents("macrophages", w, h);
  drawAgents("viruses", w, h);
  showDetails(w, h);
}

// Les cases représentent le tissu et la protection. Les agents mobiles sont dessinés par-dessus.
function drawTiles(name, w, h) {
  ctx.fillStyle = palette.getPropertyValue("--" + name);
  for (const [x, y] of board[name]) {
    const left = Math.round(x * w);
    const top = Math.round(y * h);
    const right = Math.round((x + 1) * w);
    const bottom = Math.round((y + 1) * h);
    ctx.fillRect(left, top, right - left, bottom - top);
  }
}

function drawGrid(w, h) {
  for (let x = 1; x < board.width; x++) {
    ctx.fillStyle = x % 10 === 0 ? "#0e283b" : "#193449";
    ctx.fillRect(Math.round(x * w), 0, 1, canvas.height);
  }
  for (let y = 1; y < board.height; y++) {
    ctx.fillStyle = y % 10 === 0 ? "#0e283b" : "#193449";
    ctx.fillRect(0, Math.round(y * h), canvas.width, 1);
  }
}

function drawAgents(name, w, h) {
  ctx.fillStyle = palette.getPropertyValue("--" + name);
  const radius = Math.min(w, h) * (name === "bCells" ? 0.39 : 0.48);
  for (const [x, y] of board[name]) {
    const cx = (x + 0.5) * w;
    const cy = (y + 0.5) * h;
    ctx.beginPath();
    if (name === "macrophages") {
      ctx.moveTo(cx, cy - radius);
      ctx.lineTo(cx + radius, cy);
      ctx.lineTo(cx, cy + radius);
      ctx.lineTo(cx - radius, cy);
    } else {
      ctx.arc(cx, cy, radius, 0, Math.PI * 2);
    }
    ctx.fill();
  }
}

function showDetails(w, h) {
  if (!hoveredCell) {
    details.textContent = "Survolez une case pour voir son contenu.";
    return;
  }

  const [x, y] = hoveredCell;
  const here = ([col, row]) => col === x && row === y;
  let tissue = "Cellule saine";
  if (board.infected.some(here)) tissue = "Cellule infectée";
  if (board.cleared.some(here)) tissue = "Case nettoyée";

  const info = ["(" + x + ", " + y + ")", tissue];
  if (board.protectedTiles.some(here)) info.push("Anticorps");
  for (const [name, title] of [["viruses", "Particule virale"], ["bCells", "Lymphocyte B"], ["macrophages", "Macrophage"]]) {
    const count = board[name].filter(here).length;
    if (count) info.push(title + " × " + count);
  }
  details.textContent = info.join(" · ");
  ctx.strokeStyle = "#fff";
  ctx.lineWidth = window.devicePixelRatio;
  ctx.strokeRect(x * w, y * h, w, h);
}

canvas.addEventListener("pointermove", event => {
  if (!board) return;
  const bounds = canvas.getBoundingClientRect();
  const x = Math.floor((event.clientX - bounds.left) * board.width / bounds.width);
  const y = Math.floor((event.clientY - bounds.top) * board.height / bounds.height);
  if (x < 0 || y < 0 || x >= board.width || y >= board.height) return;
  if (hoveredCell && hoveredCell[0] === x && hoveredCell[1] === y) return;
  hoveredCell = [x, y];
  draw();
});

canvas.addEventListener("pointerleave", () => {
  hoveredCell = null;
  draw();
});

new ResizeObserver(() => {
  const bounds = canvas.getBoundingClientRect();
  canvas.width = Math.round(bounds.width * window.devicePixelRatio);
  canvas.height = Math.round(bounds.height * window.devicePixelRatio);
  draw();
}).observe(canvas);
