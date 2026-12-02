#!/usr/bin/env bash
# Builds the test server the docs pictures are taken on (see SHOTS.md).
#   tools/docs-guide/install.sh          keep the world if there is one
#   tools/docs-guide/install.sh --fresh  start over with a new world and plugin folder
# Then start it with:
#   ../test-servers/start.sh profiles/betterend-docs-26.3 ../BetterEnd/build/libs/BetterEndCities-<version>.jar
set -euo pipefail
REPO="$(cd "$(dirname "$0")/../.." && pwd)"
SERVER="$REPO/../test-servers/profiles/betterend-docs-26.3"

if [ "${1:-}" = "--fresh" ]; then
    rm -rf "$SERVER/world" "$SERVER/world_nether" "$SERVER/world_the_end" "$SERVER/plugins/BetterEndCities"
fi
mkdir -p "$SERVER/plugins"
echo "paper-26.3-258.jar" > "$SERVER/server-jar"
echo "eula=true" > "$SERVER/eula.txt"

# Peaceful keeps the shulkers away; the seed puts a city with a ship near the End's outer islands.
cat > "$SERVER/server.properties" <<PROPS
server-port=25599
online-mode=false
spawn-protection=0
view-distance=5
simulation-distance=4
level-seed=emerald-smp
difficulty=peaceful
gamemode=creative
motd=Emerald SMP
white-list=false
allow-flight=true
broadcast-console-to-ops=false
PROPS
echo "Server ready in $SERVER"
