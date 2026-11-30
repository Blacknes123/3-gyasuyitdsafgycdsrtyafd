#!/bin/sh
set -eu

DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
APP_BASE_NAME=${0##*/}
APP_HOME=$DIR

DEFAULT_JVM_OPTS='"-Xmx64m" "-Xms64m"'

case "$(uname)" in
  CYGWIN* ) cygwin=true ;;
  MINGW* | MSYS* ) mingw=true ;;
  Darwin* ) darwin=true ;;
esac

if [ -n "${JAVA_HOME:-}" ]; then
  case "$(uname)" in
    CYGWIN* )
      JAVA_HOME=$(cygpath --unix "$JAVA_HOME")
      ;;
  esac
  JAVACMD=$JAVA_HOME/bin/java
else
  JAVACMD=java
fi

if ! command -v "$JAVACMD" >/dev/null 2>&1; then
  echo "ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH." >&2
  exit 1
fi

CLASSPATH="$APP_HOME/gradle/wrapper/gradle-wrapper.jar"

exec "$JAVACMD" $DEFAULT_JVM_OPTS -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
