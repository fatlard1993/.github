#!/bin/bash
# Builds test-times.jar from the jars a mod's own build has left in the Gradle cache.
cd "$(dirname "$0")"; G=~/.gradle/caches; unset JAVA_TOOL_OPTIONS
find1() { find $G/modules-2 -name "$1" | grep -v sources | sort -V | tail -1; }
CP=$G/fabric-loom/26.4/minecraft-merged.jar:$G/fabric-loom/26.4/minecraft-client-only.jar:$(find1 'fabric-client-gametest-api-v1*.jar'):$(find1 'sponge-mixin*.jar'):$(find1 'mixinextras-fabric*.jar'):$(find1 'jspecify*.jar'):$(find1 'fastutil-8*.jar'):$(find1 'fabric-loader-0*.jar')
rm -rf build/classes; mkdir -p build; javac --release 25 -proc:none -d build/classes -cp "$CP" $(find src -name "*.java") || exit 1
jar cf new.jar -C meta fabric.mod.json -C meta testtimes.mixins.json -C build/classes . && mv new.jar test-times.jar && echo built
