#!/usr/bin/env bash

set -x
set -e

#DD_AGENT_HOST=datadog.monitoring.svc.dummy-playground-gke.cluster.local
#export DD_AGENT_HOST


if [ -n "$CONFIG_SRC" ]; then
    find "$CONFIG_SRC"  -type f -exec cp {} "$CONFIG_PATH" \;
fi

ls -R

java \
  -javaagent:dd-java-agent.jar \
  -Ddd.trace.config="${CONFIG_PATH}/datadog.properties" \
  -Dsentry.properties.file="${CONFIG_PATH}/sentry.properties" \
  -Dlog4j.configurationFile="${CONFIG_PATH}/log4j2.yml" \
  -Ddd.agent.port=8126 \
  -Ddd.data.streams.enabled=true \
  -jar ktor-server-all.jar &
SERVER_PID=$!

echo ${SERVER_PID} > ${PID_FILE}
