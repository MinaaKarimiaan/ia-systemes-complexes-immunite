#!/bin/sh
set -eu
cd "$(dirname "$0")"

# Compile le code Java et lance le serveur en lui indiquant le dossier de l’interface web.
javac --release 17 -encoding UTF-8 -d build/classes \
  -sourcepath simulationServeur/src simulationServeur/src/simulation/web/SimulationServer.java
exec java -cp build/classes simulation.web.SimulationServer "${1:-8080}" simulationAPP
