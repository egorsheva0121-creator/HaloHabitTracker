#!/bin/sh
# Minimal Gradle wrapper launcher — prefer Android Studio's Gradle sync.
# If the binary wrapper jar is missing, install the Gradle wrapper from Studio
# or run: gradle wrapper --gradle-version 8.9

DIR="$(cd "$(dirname "$0")" && pwd)"
if [ -f "$DIR/gradle/wrapper/gradle-wrapper.jar" ]; then
  exec java -jar "$DIR/gradle/wrapper/gradle-wrapper.jar" "$@"
fi

if command -v gradle >/dev/null 2>&1; then
  exec gradle "$@"
fi

echo "Gradle wrapper JAR not found. Open this project in Android Studio to generate it,"
echo "or install Gradle 8.9 and run: gradle wrapper"
exit 1
