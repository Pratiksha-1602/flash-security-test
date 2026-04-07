CREATE TABLE application.features (
	id uuid NOT NULL,
	"name" varchar(50) NOT NULL,
	ttl_hr numeric NOT NULL,
	status varchar(20) NOT NULL,
	created_at timestamp NOT NULL,
	created_by varchar(100) NOT NULL,
	updated_at timestamp NOT NULL,
	updated_by varchar(100) NOT NULL,
	CONSTRAINT feature_pkey PRIMARY KEY (id)
);