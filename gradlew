#!/usr/bin/env bash
# Publisher invokes Gradle from the checkout root.
set -eu
cd "$(dirname "$0")/apps/android"
exec ./gradlew "$@"
