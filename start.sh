#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BUILD_DIR="$ROOT/.build"

rm -rf "$BUILD_DIR"
mkdir -p "$BUILD_DIR"

find "$ROOT/src/main/java" -name '*.java' -print0 | xargs -0 javac -d "$BUILD_DIR"

exec java -cp "$BUILD_DIR" com.example.drawing.Main
