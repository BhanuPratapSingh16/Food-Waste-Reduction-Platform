ALTER TABLE suppliers
    ADD COLUMN user_id UUID;

ALTER TABLE suppliers
    ALTER COLUMN user_id SET NOT NULL;

ALTER TABLE suppliers
    DROP CONSTRAINT suppliers_pkey;

ALTER TABLE suppliers
    ADD CONSTRAINT suppliers_pkey PRIMARY KEY (user_id);

ALTER TABLE suppliers
    DROP COLUMN id;