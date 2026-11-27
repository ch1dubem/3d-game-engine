#!/bin/sh
set -eu

repo_root=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
build_dir=$(mktemp -d)
trap 'rm -rf "$build_dir"' EXIT HUP INT TERM

javac -d "$build_dir/classes" "$repo_root/src/main/java/com/dubem/engine/FixedStepClock.java" "$repo_root/tests/FixedStepClockTest.java"
java -cp "$build_dir/classes" com.dubem.engine.FixedStepClockTest

if command -v mvn >/dev/null 2>&1; then
  (cd "$repo_root" && mvn -q test)
else
  echo "Maven build skipped: mvn is not installed."
fi
