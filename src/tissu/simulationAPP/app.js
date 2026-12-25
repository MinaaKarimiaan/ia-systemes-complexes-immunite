import { showBoard } from "./board.js";

const byId = id => document.getElementById(id);
const play = byId("play");
const speedButtons = document.querySelectorAll("[data-speed]");
const turnDelay = 70;
const labels = {
  READY: "准备就绪",
  ACTIVE: "运行中",
  CLEANING: "清理中",
  CLEARED: "已清除",
  EXHAUSTED: "健康组织耗尽"
};

let board = null;
let running = false;
let speed = 1;
let timer;
let queue = Promise.resolve();

// Les boutons contrôlent le défilement. Le serveur calcule chaque tour.
play.onclick = () => {
  if (!board) {
    send("state");
  } else if (running) {
    running = false;
    clearTimeout(timer);
  } else if (board.canAdvance) {
    running = true;
    schedule(turnDelay / speed);
  } else {
    infect();
  }
  updateButtons();
};

function infect() {
  // Si la simulation est en pause, l’ajout de particules ne relance pas le défilement.
  if (!board.canAdvance) running = true;
  send("infect");
  updateButtons();
}

byId("infect").onclick = infect;
byId("step").onclick = () => send("step");
byId("reset").onclick = () => {
  running = false;
  send("reset");
  updateButtons();
};

for (const button of speedButtons) {
  button.onclick = () => {
    speed = Number(button.dataset.speed);
    for (const choice of speedButtons) {
      choice.setAttribute("aria-pressed", choice === button);
    }
  };
}

// Les requêtes sont envoyées une par une, dans l’ordre des clics.
function send(action) {
  clearTimeout(timer);
  queue = queue.then(() => request(action));
}

async function request(action) {
  clearTimeout(timer);
  try {
    const method = action === "state" ? "GET" : "POST";
    const response = await fetch("/api/" + action, { method });
    if (!response.ok) throw new Error("HTTP " + response.status);

    board = await response.json();
    if (!board.canAdvance) running = false;
    showBoard(board);
    showStats();
    // Après chaque ajout, on attend une demi-seconde pour voir les particules sur la dernière ligne.
    if (running) schedule(action === "infect" ? 500 : turnDelay / speed);
  } catch (error) {
    console.error(error);
    running = false;
    board = null;
  }
  updateButtons();
}

function schedule(delay) {
  clearTimeout(timer);
  timer = setTimeout(() => send("step"), delay);
}

function updateButtons() {
  const paused = board?.canAdvance && !running;
  const exhausted = board?.phase === "EXHAUSTED";
  const status = byId("status");
  if (!board) status.textContent = "连接中断";
  else if (paused) status.textContent = "已暂停";
  else status.textContent = labels[board.phase];
  status.classList.toggle("paused", paused);
  status.classList.toggle("failed", !board || exhausted);

  play.classList.toggle("playing", running);
  const playText = byId("playText");
  if (!board) playText.textContent = "重新连接";
  else if (running) playText.textContent = "暂停模拟";
  else if (paused) playText.textContent = "继续模拟";
  else playText.textContent = "开始模拟";
  play.disabled = exhausted;
  byId("infect").disabled = !board || exhausted;
  byId("step").disabled = !paused;
  byId("reset").disabled = !board;
  byId("error").hidden = Boolean(board);
}

function showStats() {
  document.querySelector("main").classList.toggle("demo", !board.immuneEnabled);
  byId("title").textContent = board.immuneEnabled ? "免疫棋盘" : "感染传播";
  byId("dimensions").textContent = board.width + " × " + board.height;
  byId("turn").textContent = "第 " + board.turn.toLocaleString("zh-CN") + " 回合";
  byId("waveHint").textContent = "每次在底行连续 " + board.waveSize + " 格投放病毒";

  const counts = {
    healthy: board.healthyCount,
    infected: board.infected.length,
    destroyed: board.destroyed.length,
    cleared: board.cleared.length,
    viruses: board.viruses.length,
    bCells: board.bCells.length,
    macrophages: board.macrophages.length,
    protectedTiles: board.protectedTiles.length
  };
  for (const [name, count] of Object.entries(counts)) {
    byId(name).textContent = count.toLocaleString("zh-CN") + (name === "protectedTiles" ? " 格" : "");
  }

  const total = board.width * board.height;
  for (const name of ["healthy", "infected", "destroyed", "cleared"]) {
    document.querySelector(".bar ." + name).style.width = 100 * counts[name] / total + "%";
  }
  byId("healthyRate").textContent = "健康 " + (100 * counts.healthy / total).toFixed(2) + "%";
}

send("state");
