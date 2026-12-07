#!/bin/sh

##############################################################################
# Gradle start up script for POSIX generated for Gradle 8.14.3
##############################################################################

APP_HOME=$( cd "$(dirname -- "$0")" && pwd -P ) || exit
CLASSPATH=$APP_HOME/gradle/wrapper/gradle-wrapper.jar

if [ -n "$JAVA_HOME" ] ; then
    JAVACMD="$JAVA_HOME/bin/java"
else
    JAVACMD="java"
fi

if [ ! -f "$CLASSPATH" ]; then
    echo "gradle/wrapper/gradle-wrapper.jar not found. Run 'gradle wrapper --gradle-version 8.14.3' first." >&2
    exit 1
fi

exec "$JAVACMD" -Xmx64m -Xms64m "-Dorg.gradle.appname=gradlew" -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
