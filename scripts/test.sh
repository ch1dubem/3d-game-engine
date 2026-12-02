#!/bin/sh
set -eu

repo_root=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
build_dir=$(mktemp -d)
trap 'rm -rf "$build_dir"' EXIT HUP INT TERM

javac -d "$build_dir/classes" "$repo_root/src/main/java/com/dubem/engine/FixedStepClock.java" "$repo_root/src/main/java/com/dubem/engine/TriangleMeshData.java" "$repo_root/src/main/java/com/dubem/engine/QuadMeshData.java" "$repo_root/src/main/java/com/dubem/engine/CubeMeshData.java" "$repo_root/src/main/java/com/dubem/engine/TextureImageData.java" "$repo_root/src/main/java/com/dubem/engine/Utils.java" "$repo_root/tests/FixedStepClockTest.java" "$repo_root/tests/TriangleDataTest.java" "$repo_root/tests/QuadMeshDataTest.java" "$repo_root/tests/CubeMeshDataTest.java" "$repo_root/tests/TextureImageDataTest.java" "$repo_root/tests/ShaderResourceTest.java"
python3 - "$repo_root/pom.xml" <<'PYCONFIG'
import sys
import xml.etree.ElementTree as ET

root = ET.parse(sys.argv[1]).getroot()
ns = {"m": "http://maven.apache.org/POM/4.0.0"}
deps = root.findall("./m:dependencies/m:dependency", ns)
assert any(
    dep.findtext("m:groupId", namespaces=ns) == "org.joml"
    and dep.findtext("m:artifactId", namespaces=ns) == "joml"
    for dep in deps
), "JOML dependency is missing"
print("Build configuration checks passed: 1")
PYCONFIG

cp -R "$repo_root/src/main/resources/." "$build_dir/classes/"
java -cp "$build_dir/classes" com.dubem.engine.FixedStepClockTest
java -cp "$build_dir/classes" com.dubem.engine.TriangleDataTest
java -cp "$build_dir/classes" com.dubem.engine.QuadMeshDataTest
java -cp "$build_dir/classes" com.dubem.engine.CubeMeshDataTest
java -cp "$build_dir/classes" com.dubem.engine.TextureImageDataTest
java -cp "$build_dir/classes" com.dubem.engine.ShaderResourceTest

if command -v mvn >/dev/null 2>&1; then
  (cd "$repo_root" && mvn -q test)
else
  echo "Maven build skipped: mvn is not installed."
fi
