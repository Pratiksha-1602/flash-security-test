CREATE TABLE application.deployments (
	id uuid NOT NULL,
	feature_id uuid NOT NULL,
	feature_name varchar(50) NOT NULL,
	status varchar(20) NOT NULL,
	repository text NOT NULL,
	branch varchar(50) NOT NULL,
	service varchar(50) NOT NULL,
	"namespace" varchar(50) NOT NULL,
	server_type varchar(50) NOT NULL,
	shard_type varchar(50) NOT NULL,
	deployment_url text NOT NULL,
	created_at timestamp NOT NULL,
	created_by varchar(100) NOT NULL,
	updated_at timestamp NOT NULL,
	updated_by varchar(100) NOT NULL,
	CONSTRAINT deployments_pkey PRIMARY KEY (id)
);

ALTER TABLE application.deployments ADD CONSTRAINT fk_feature FOREIGN KEY (feature_id) REFERENCES application.features(id);
