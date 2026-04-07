CREATE TABLE application.webhook_subscription (
    id UUID PRIMARY KEY,
    owner_id UUID NOT NULL,
    webhook_metadata_id UUID NOT NULL,
    created_at TIMESTAMP NOT NULL,
    created_by VARCHAR(100) NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    updated_by VARCHAR(100) NOT NULL,
    CONSTRAINT fk_subscription_owner FOREIGN KEY (owner_id) REFERENCES application.webhook_owner(id),
    CONSTRAINT fk_subscription_metadata FOREIGN KEY (webhook_metadata_id) REFERENCES application.webhook_metadata(id)
);

CREATE INDEX idx_subscription_owner_id ON application.webhook_subscription(owner_id);
CREATE INDEX idx_subscription_metadata_id ON application.webhook_subscription(webhook_metadata_id);
