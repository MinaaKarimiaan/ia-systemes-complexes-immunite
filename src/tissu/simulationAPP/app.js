import { showBoard } from "./board.js";

const byId = id => document.getElementById(id);
const play = byId("play");
const speedButtons = document.querySelectorAll("[data-speed]");
const turnDelay = 70;
const labels = {
  READY: "Prêt",
  ACTIVE: "En cours",
  CLEANING: "Nettoyage",
  CLEARED: "Infection résolue",
  EXHAUSTED: "Tissu épuisé"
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
  // Une nouvelle introduction conserve la pause si la simulation est déjà en pause.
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
    // La grille reste visible une demi-seconde avant le premier déplacement.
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
  if (!board) status.textContent = "Déconnecté";
  else if (paused) status.textContent = "En pause";
  else status.textContent = labels[board.phase];
  status.classList.toggle("paused", paused);
  status.classList.toggle("failed", !board || exhausted);

  play.classList.toggle("playing", running);
  const playText = byId("playText");
  if (!board) playText.textContent = "Se reconnecter";
  else if (running) playText.textContent = "Pause";
  else if (paused) playText.textContent = "Reprendre";
  else playText.textContent = "Démarrer";
  play.disabled = exhausted;
  byId("infect").disabled = !board || exhausted;
  byId("step").disabled = !paused;
  byId("reset").disabled = !board;
  byId("error").hidden = Boolean(board);
}

function showStats() {
  document.querySelector("main").classList.toggle("demo", !board.immuneEnabled);
  byId("title").textContent = board.immuneEnabled ? "Immunité" : "Infection";
  byId("dimensions").textContent = board.width + " × " + board.height;
  byId("turn").textContent = "Tour " + board.turn.toLocaleString("fr-FR");
  byId("waveHint").textContent = "Une particule par case sur " + board.waveSize + " cases contiguës de la dernière ligne.";

  const counts = {
    healthy: board.healthyCount,
    infected: board.infected.length,
    cleared: board.cleared.length,
    viruses: board.viruses.length,
    bCells: board.bCells.length,
    macrophages: board.macrophages.length,
    protectedTiles: board.protectedTiles.length
  };
  for (const [name, count] of Object.entries(counts)) {
    byId(name).textContent = count.toLocaleString("fr-FR") + (name === "protectedTiles" ? " cases" : "");
  }

  const total = board.width * board.height;
  for (const name of ["healthy", "infected", "cleared"]) {
    document.querySelector(".bar ." + name).style.width = 100 * counts[name] / total + "%";
  }
  byId("healthyRate").textContent = (counts.healthy / total).toLocaleString("fr-FR", { style: "percent", maximumFractionDigits: 2 }) + " saines";
}

send("state");
