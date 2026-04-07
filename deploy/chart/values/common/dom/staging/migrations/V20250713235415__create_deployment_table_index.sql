CREATE INDEX idx_deployments_feature_status_created_at ON application.deployments (feature_id, status, created_at DESC);
CREATE INDEX idx_features_status_updated_at ON application.features (status, updated_at);
