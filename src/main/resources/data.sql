-- ==========================
-- WAREHOUSES
-- ==========================

INSERT INTO warehouses
(name, location, capacity, active, deleted, created_at, version)
VALUES
('Hyderabad Warehouse','Hyderabad',500,true,false,CURRENT_TIMESTAMP,0);

INSERT INTO warehouses
(name, location, capacity, active, deleted, created_at, version)
VALUES
('Bangalore Warehouse','Bangalore',700,true,false,CURRENT_TIMESTAMP,0);

INSERT INTO warehouses
(name, location, capacity, active, deleted, created_at, version)
VALUES
('Chennai Warehouse','Chennai',600,true,false,CURRENT_TIMESTAMP,0);


-- ==========================
-- PRODUCTS
-- ==========================

INSERT INTO products
(name, sku, total_stock)
VALUES
('Laptop','LAP101',100);

INSERT INTO products
(name, sku, total_stock)
VALUES
('Mouse','MOU102',200);

INSERT INTO products
(name, sku, total_stock)
VALUES
('Keyboard','KEY103',150);


-- ==========================
-- INVENTORY
-- ==========================

INSERT INTO warehouse_inventory
(warehouse_id, product_id, available_quantity, version)
VALUES
(1,1,50,0);

INSERT INTO warehouse_inventory
(warehouse_id, product_id, available_quantity, version)
VALUES
(2,1,30,0);

INSERT INTO warehouse_inventory
(warehouse_id, product_id, available_quantity, version)
VALUES
(3,1,20,0);

INSERT INTO warehouse_inventory
(warehouse_id, product_id, available_quantity, version)
VALUES
(1,2,100,0);

INSERT INTO warehouse_inventory
(warehouse_id, product_id, available_quantity, version)
VALUES
(2,2,50,0);

INSERT INTO warehouse_inventory
(warehouse_id, product_id, available_quantity, version)
VALUES
(3,3,150,0);