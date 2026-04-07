CREATE TABLE application.webhook_triggers (
    id UUID PRIMARY KEY,
    feature_id UUID NOT NULL,
    deployment_id UUID NOT NULL,
    webhook_subscription_id UUID NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_triggers_feature FOREIGN KEY (feature_id) REFERENCES application.features(id),
    CONSTRAINT fk_triggers_deployment FOREIGN KEY (deployment_id) REFERENCES application.deployments(id),
    CONSTRAINT fk_triggers_subscription FOREIGN KEY (webhook_subscription_id) REFERENCES application.webhook_subscription(id)
);
