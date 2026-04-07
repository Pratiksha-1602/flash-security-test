#!/usr/bin/env bash

set -x
set -e

if [ -n "$CONFIG_SRC" ]; then
    find "$CONFIG_SRC"  -type f -exec cp {} "$CONFIG_PATH" \;
fi

# Flash job server changes start ------------------------------
printenv
FEATURE_NAME="${FLASH_FEATURE_NAME}"
echo "Feature name: ${FEATURE_NAME}"

if [ -n "${FEATURE_NAME}" ]; then
  mkdir -p "${CONFIG_PATH}/properties"
  if [ -n "$CONFIG_SRC" ]; then
    find "$CONFIG_SRC"  -type f \
    ! -name "pubsub_application.properties" \
    -exec cp {} "$CONFIG_PATH" \;
  fi
  FEATURE_PROPERTIES_FILE="${CONFIG_SRC}/pubsub_application_flash.properties"
  sed "s/<feature_name>/$FEATURE_NAME/g" "$FEATURE_PROPERTIES_FILE" > "${CONFIG_PATH}/pubsub_application.properties"
fi
# Flash job server changes end -----------------------------

java \
  -javaagent:dd-java-agent.jar \
  -Ddd.trace.config="${CONFIG_PATH}/datadog.properties" \
  -Dsentry.properties.file="${CONFIG_PATH}/sentry.properties" \
  -Dlog4j.configurationFile="${CONFIG_PATH}/log4j2.yml" \
  -Ddd.agent.port=8126 \
  -Ddd.data.streams.enabled=true \
  -XX:+ExitOnOutOfMemoryError \
  -jar job-server-all.jar