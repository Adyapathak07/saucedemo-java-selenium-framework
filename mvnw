#!/bin/sh
# Maven Wrapper bootstrap script. Downloads the configured Maven distribution when needed.
set -eu

MAVEN_VERSION=3.9.9
WRAPPER_DIR="${MAVEN_USER_HOME:-${HOME}/.m2}/wrapper/dists/apache-maven-${MAVEN_VERSION}-bin"
MAVEN_HOME="${WRAPPER_DIR}/apache-maven-${MAVEN_VERSION}"
MAVEN_BIN="${MAVEN_HOME}/bin/mvn"

if [ ! -x "${MAVEN_BIN}" ]; then
    mkdir -p "${WRAPPER_DIR}"
    ARCHIVE="${WRAPPER_DIR}/apache-maven-${MAVEN_VERSION}-bin.zip"
    URL="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/${MAVEN_VERSION}/apache-maven-${MAVEN_VERSION}-bin.zip"
    if command -v curl >/dev/null 2>&1; then
        curl -fsSL "${URL}" -o "${ARCHIVE}"
    elif command -v wget >/dev/null 2>&1; then
        wget -q "${URL}" -O "${ARCHIVE}"
    else
        echo "curl or wget is required to download Maven." >&2
        exit 1
    fi
    unzip -q -o "${ARCHIVE}" -d "${WRAPPER_DIR}"
    rm -f "${ARCHIVE}"
fi

exec "${MAVEN_BIN}" "$@"
