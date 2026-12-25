#!/bin/sh
set -eu
cd "$(dirname "$0")"

# Compiler les sources Java et démarrer le serveur avec le répertoire de l’interface.
javac --release 17 -encoding UTF-8 -d build/classes \
  -sourcepath simulationServeur/src simulationServeur/src/simulation/web/SimulationServer.java
exec java -cp build/classes simulation.web.SimulationServer "${1:-8080}" simulationAPP
