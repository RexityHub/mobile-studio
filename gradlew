#!/bin/sh
if [ -n "$JAVA_HOME" ] ; then
    if [ -x "$JAVA_HOME/jre/sh/java" ] ; then JAVACMD="$JAVA_HOME/jre/sh/java"; else JAVACMD="$JAVA_HOME/bin/java"; fi
    if [ ! -x "$JAVACMD" ] ; then echo "ERROR: JAVA_HOME invalid: $JAVA_HOME"; exit 1; fi
else
    JAVACMD="java"
    which java >/dev/null 2>&1 || { echo "ERROR: JAVA_HOME not set and no java in PATH"; exit 1; }
fi
WRAPPER_JAR="gradle/wrapper/gradle-wrapper.jar"
if [ ! -f "$WRAPPER_JAR" ] ; then echo "ERROR: Could not find $WRAPPER_JAR"; exit 1; fi
exec "$JAVACMD" -jar "$WRAPPER_JAR" "$@"
