CREATE TABLE orders(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    customer_id UUID NOT NULL,
    supplier_id UUID NOT NULL,
    total_amount NUMERIC(10, 2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_order_status
            CHECK (status IN (
                         'PENDING',
                         'CONFIRMED',
                         'READY_FOR_PICKUP',
                         'COMPLETED',
                         'CANCELLED',
                         'REJECTED'
           ))
);



CREATE TABLE order_items(
    order_item_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_id UUID NOT NULL REFERENCES orders(id)
        ON DELETE CASCADE,
    food_id UUID NOT NULL,
    food_name VARCHAR(150) NOT NULL,
    price NUMERIC(10, 2) NOT NULL
);

CREATE INDEX idx_orders_customer ON orders(customer_id);
CREATE INDEX idx_orders_supplier ON orders(supplier_id);
CREATE INDEX idx_orders_status ON orders(status);
CREATE INDEX idx_order_items_food ON order_items(food_id);