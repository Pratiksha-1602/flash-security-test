FROM us-central1-docker.pkg.dev/dummy-project-prod-0000/dummy-base/jre21:v1

WORKDIR /home/app

COPY servers/ktor/build/libs/ktor-server-all.jar ./
COPY servers/ktor/deploy/scripts/ ./

ARG env
ARG STACK

RUN mkdir -p logs
VOLUME ["/home/app/logs"]

ENTRYPOINT ["bash", "entry_point.sh"]
CMD ["run.sh", "flash-http.pid", "logs/start.log", "logs/flash-http.dead"]
