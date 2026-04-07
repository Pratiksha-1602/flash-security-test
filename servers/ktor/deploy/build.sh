
#!/bin/bash

set -x
set -e

ENV=$1
STACKS=$2


./gradlew --console=plain -Penv=${ENV} clean ktor-server:shadowJar

cp "servers/ktor/build/libs/ktor-server-all.jar" .
