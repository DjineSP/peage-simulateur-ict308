#!/usr/bin/env bash
#
# Compile et lance le simulateur de peage SANS Maven (javac/java uniquement).
#
# Usage :
#   ./run.sh                 # lance la demo graphique (ui.DemoLauncher)
#   ./run.sh ui.DemoLauncher # idem, explicitement
#   ./run.sh Main            # lance une autre classe possedant un main()
#   ./run.sh --build         # compile seulement, sans lancer
#
# Point important : on compile TOUJOURS depuis la racine des sources
# (src/main/java) pour que les packages core/, concurrency/, persistence/
# et ui/ se voient entre eux. Compiler un fichier isole depuis l'interieur
# d'un package (ex: cd ui && javac DemoLauncher.java) echoue car javac n'y
# retrouve pas le package core.
#
set -euo pipefail

# Se place a la racine du projet (dossier de ce script)
cd "$(dirname "$0")"

SRC="src/main/java"
RES="src/main/resources"
OUT="target/classes"
MAIN="${1:-ui.DemoLauncher}"

echo "→ Compilation de tout $SRC ..."
rm -rf "$OUT"
mkdir -p "$OUT"
# Liste tous les .java puis compile en une passe
find "$SRC" -name '*.java' > target/sources.txt
javac -encoding UTF-8 -d "$OUT" @target/sources.txt
echo "  ✓ Compilation OK ($(find "$OUT" -name '*.class' | wc -l | tr -d ' ') classes)"

if [ "$MAIN" = "--build" ]; then
  echo "→ Build seul demande, pas de lancement."
  exit 0
fi

# Classpath : classes compilees + ressources (db.properties, schema.sql).
# Si un jour vous ajoutez le driver MySQL, deposez-le dans lib/ : il sera
# automatiquement pris en compte (necessaire pour la vraie persistance).
CP="$OUT:$RES"
if compgen -G "lib/*.jar" > /dev/null; then
  CP="$CP:lib/*"
fi

echo "→ Lancement de $MAIN"
exec java -cp "$CP" "$MAIN"
