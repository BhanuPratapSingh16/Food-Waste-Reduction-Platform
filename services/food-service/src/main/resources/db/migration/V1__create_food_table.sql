CREATE TABLE food_items(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    supplier_id uuid not null,
    name VARCHAR(50) not null,
    description TEXT,
    quantity DECIMAL(10, 2) not null,
    unit VARCHAR(20) NOT NULL,
    price DECIMAL(10, 2) not null,
    prepared_at TIMESTAMPTZ,
    expiry_at TIMESTAMPTZ NOT NULL,
    supplier_name VARCHAR(100),
    pickup_address TEXT,
    pickup_city VARCHAR(50),
    pickup_state VARCHAR(50),
    pickup_pincode VARCHAR(10),

    status VARCHAR(30) NOT NULL DEFAULT 'AVAILABLE',

    CONSTRAINT chk_food_quantity CHECK (quantity > 0),
    CONSTRAINT chk_food_status CHECK (
        status IN (
                   'AVAILABLE',
                   'SOLD',
                   'EXPIRED',
                   'UNAVAILABLE'
            )
    )
);