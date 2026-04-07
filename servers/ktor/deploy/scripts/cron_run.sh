#!/usr/bin/env bash

set -x
set -e

#DD_AGENT_HOST=datadog.monitoring.svc.dummy-playground-gke.cluster.local
#export DD_AGENT_HOST


if [ -n "$CONFIG_SRC" ]; then
    find "$CONFIG_SRC"  -type f -exec cp {} "$CONFIG_PATH" \;
fi

java \
  -cp ktor-server-all.jar \
  in.porter.flash.servers.cron.CleanUpDeploymentCronServiceKt
