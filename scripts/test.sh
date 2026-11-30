#!/bin/sh
set -eu

repo_root=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
build_dir=$(mktemp -d)
trap 'rm -rf "$build_dir"' EXIT HUP INT TERM

javac -d "$build_dir/classes" "$repo_root/src/main/java/com/dubem/engine/FixedStepClock.java" "$repo_root/src/main/java/com/dubem/engine/TriangleMeshData.java" "$repo_root/src/main/java/com/dubem/engine/QuadMeshData.java" "$repo_root/src/main/java/com/dubem/engine/Utils.java" "$repo_root/tests/FixedStepClockTest.java" "$repo_root/tests/TriangleDataTest.java" "$repo_root/tests/QuadMeshDataTest.java" "$repo_root/tests/ShaderResourceTest.java"
cp -R "$repo_root/src/main/resources/." "$build_dir/classes/"
java -cp "$build_dir/classes" com.dubem.engine.FixedStepClockTest
java -cp "$build_dir/classes" com.dubem.engine.TriangleDataTest
java -cp "$build_dir/classes" com.dubem.engine.QuadMeshDataTest
java -cp "$build_dir/classes" com.dubem.engine.ShaderResourceTest

if command -v mvn >/dev/null 2>&1; then
  (cd "$repo_root" && mvn -q test)
else
  echo "Maven build skipped: mvn is not installed."
fi
