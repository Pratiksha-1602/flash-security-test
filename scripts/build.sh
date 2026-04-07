#!/bin/bash

set -x
set -e

ENV=$1
SERVICE_TYPE=$2


echo "$ENV"

if [ "$ENV" == "prod" ]; then
  ./gradlew clean
fi

if [ "$ENV" == "stag" ]; then
  ENV="staging"
fi

if [ "$SERVICE_TYPE" == "web" ]; then
  ./gradlew ktor-server:shadowJar -Penv=${ENV}
elif [ "$SERVICE_TYPE" == "job" ]; then
  ./gradlew job-server:shadowJar -Penv=${ENV}
else
  ./gradlew ktor-server:shadowJar -Penv=${ENV} job-server:shadowJar -Penv=${ENV}
fi