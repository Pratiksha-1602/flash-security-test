CREATE TABLE application.webhook_metadata (
    id UUID PRIMARY KEY,
    url TEXT UNIQUE NOT NULL,
    params JSONB,
    created_at TIMESTAMP NOT NULL,
    created_by VARCHAR(100) NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    updated_by VARCHAR(100) NOT NULL
);
