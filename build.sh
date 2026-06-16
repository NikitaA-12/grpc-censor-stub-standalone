#!/bin/bash

# Используем корректный URL для скачивания Maven
MAVEN_VERSION=3.9.16
MAVEN_ZIP="apache-maven-${MAVEN_VERSION}-bin.zip"
MAVEN_URL="https://dlcdn.apache.org/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.zip"

echo "Downloading Maven ${MAVEN_VERSION}..."
curl -L -O "$MAVEN_URL" || wget "$MAVEN_URL"

# Проверяем скачивание
if [ ! -f "$MAVEN_ZIP" ]; then
    echo "Error: Failed to download Maven"
    exit 1
fi

echo "Unpacking Maven..."
unzip -q -o "$MAVEN_ZIP"

echo "Building project..."
./apache-maven-${MAVEN_VERSION}/bin/mvn clean package

echo "Cleaning up..."
rm "$MAVEN_ZIP"
rm -rf apache-maven-${MAVEN_VERSION}

echo "Build completed!"