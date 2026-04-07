#!/bin/bash

set -x
set -e

ENV=$1
MODULE_PATH="servers/job"
SERVER_COMMONS_PATH="servers/commons"

[[ $ENV == "masterbox" ]] && ENV="staging"

echo $BUILD_NUMBER >  sqs/server/deploy/docker/.version

./gradlew --console=plain -Penv=${env} clean job-server:shadowJar
cp "servers/job/build/libs/job-server-all.jar" .


