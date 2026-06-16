#!/bin/bash

JAVA_OPTS="\
--add-opens java.base/java.nio=ALL-UNNAMED \
--add-opens java.base/sun.nio.ch=ALL-UNNAMED \
--add-opens java.base/java.lang=ALL-UNNAMED \
-Dio.netty.tryReflectionSetAccessible=true \
-Dio.netty.noUnsafe=false \
--sun-misc-unsafe-memory-access=allow"

java $JAVA_OPTS -jar target/grpc-censor-stub-standalone.jar "$@"