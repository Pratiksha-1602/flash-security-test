CREATE TABLE application.deployments_meta (
    deployment_id UUID PRIMARY KEY,
    application_path TEXT NULL,
    helm_path TEXT NULL,
    CONSTRAINT fk_deployment
        FOREIGN KEY (deployment_id)
        REFERENCES application.deployments(id)
        ON DELETE CASCADE
);
