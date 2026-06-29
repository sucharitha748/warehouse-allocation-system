DROP TABLE IF EXISTS stock_transfer;
DROP TABLE IF EXISTS allocations;
DROP TABLE IF EXISTS warehouse_inventory;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS warehouses;

CREATE TABLE warehouses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    location VARCHAR(150) NOT NULL,
    capacity INT NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP,
    version BIGINT DEFAULT 0
);

CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    sku VARCHAR(50) UNIQUE NOT NULL,
    total_stock INT NOT NULL
);

CREATE TABLE warehouse_inventory (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    warehouse_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    available_quantity INT NOT NULL,
    version BIGINT DEFAULT 0,

    CONSTRAINT fk_inventory_warehouse
        FOREIGN KEY (warehouse_id)
        REFERENCES warehouses(id),

    CONSTRAINT fk_inventory_product
        FOREIGN KEY (product_id)
        REFERENCES products(id)
);

CREATE TABLE allocations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    warehouse_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    allocated_at TIMESTAMP,
    status VARCHAR(30),

    CONSTRAINT fk_allocation_warehouse
        FOREIGN KEY (warehouse_id)
        REFERENCES warehouses(id),

    CONSTRAINT fk_allocation_product
        FOREIGN KEY (product_id)
        REFERENCES products(id)
);

CREATE TABLE stock_transfer (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    source_warehouse_id BIGINT NOT NULL,
    target_warehouse_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    transfer_date TIMESTAMP,

    CONSTRAINT fk_transfer_source
        FOREIGN KEY (source_warehouse_id)
        REFERENCES warehouses(id),

    CONSTRAINT fk_transfer_target
        FOREIGN KEY (target_warehouse_id)
        REFERENCES warehouses(id),

    CONSTRAINT fk_transfer_product
        FOREIGN KEY (product_id)
        REFERENCES products(id)
);