#!/bin/sh
cd "$(dirname "$0")"
exec ./gradlew --console=plain run "$@"
