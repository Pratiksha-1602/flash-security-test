FROM us-central1-docker.pkg.dev/dummy-project-prod-0000/dummy-base/jre21:v1

WORKDIR /home/app

COPY servers/job/build/libs/job-server-all.jar ./
COPY servers/job/deploy/scripts/ .

ENTRYPOINT ["bash", "run.sh"]