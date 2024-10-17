-- Inserting into bunker_operation
INSERT INTO bunker_operation (start_time, end_time)
VALUES ('2024-09-25 08:00:00', '2024-09-25 10:00:00'),
       ('2024-09-26 10:00:00', '2024-09-26 12:00:00'),
       ('2024-09-27 13:00:00', '2024-09-27 15:00:00'),
       ('2024-09-28 15:00:00', '2024-09-28 17:00:00'),
       ('2024-09-29 17:00:00', '2024-09-29 19:00:00');

-- Inserting into customer_party
INSERT INTO customer_party (customer_id, address, name)
VALUES (gen_random_uuid(), '123 Elm St', 'Customer A'),
       (gen_random_uuid(), '456 Oak St', 'Customer B'),
       (gen_random_uuid(), '789 Pine Rd', 'Customer C'),
       (gen_random_uuid(), '101 Maple Dr', 'Customer D'),
       (gen_random_uuid(), '202 Birch Ln', 'Customer E');

-- Inserting into inspection_operation
INSERT INTO inspection_operation (start_time, end_time, inspection_number)
VALUES ('2024-09-25 08:00:00', '2024-09-25 10:00:00', 'Inspection001'),
       ('2024-09-26 10:00:00', '2024-09-26 12:00:00', 'Inspection002'),
       ('2024-09-27 13:00:00', '2024-09-27 15:00:00', 'Inspection003'),
       ('2024-09-28 15:00:00', '2024-09-28 17:00:00', 'Inspection004'),
       ('2024-09-29 17:00:00', '2024-09-29 19:00:00', 'Inspection005');

-- Inserting into material
INSERT INTO material (description, material_type, storage_price, selling_price)
VALUES ('Gips', 'GP', 1.00, 13.0),
       ('Ijzererts', 'FE', 5.0, 110.0),
       ('Cement', 'CT', 3.0, 95.0),
       ('Petcoke', 'PC', 10.0, 210.0),
       ('Slak', 'SK', 7.0, 160.0);

-- Inserting into order_line
INSERT INTO order_line (quantity, material_material_id)
VALUES (10, (SELECT material_id FROM material LIMIT 1 OFFSET 0)),
       (20, (SELECT material_id FROM material LIMIT 1 OFFSET 1)),
       (15, (SELECT material_id FROM material LIMIT 1 OFFSET 2)),
       (25, (SELECT material_id FROM material LIMIT 1 OFFSET 3)),
       (30, (SELECT material_id FROM material LIMIT 1 OFFSET 4));

-- Inserting into seller_party
INSERT INTO seller_party (seller_id, name, address)
VALUES (gen_random_uuid(), 'Seller A', '999 Willow St'),
       (gen_random_uuid(), 'Seller B', '888 Maple St'),
       (gen_random_uuid(), 'Seller C', '777 Cedar St'),
       (gen_random_uuid(), 'Seller D', '666 Spruce St'),
       (gen_random_uuid(), 'Seller E', '555 Palm St');

-- Inserting into ship
INSERT INTO ship (ship_number)
VALUES ('Ship001'),
       ('Ship002'),
       ('Ship003'),
       ('Ship004'),
       ('Ship005');

-- Inserting into purchase_order (with 2 for Ship001)
INSERT INTO purchase_order (customer_party_customer_id, seller_party_seller_id, referenceuuid, po_nr, ship_ship_number)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 0), (SELECT seller_id FROM seller_party LIMIT 1 OFFSET 0), gen_random_uuid(), 'PO12345', 'Ship001'),
       ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 0), (SELECT seller_id FROM seller_party LIMIT 1 OFFSET 0), gen_random_uuid(), 'PO12346', 'Ship001'), -- Second PO for Ship001
       ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 1), (SELECT seller_id FROM seller_party LIMIT 1 OFFSET 1), gen_random_uuid(), 'PO67890', 'Ship002'),
       ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 2), (SELECT seller_id FROM seller_party LIMIT 1 OFFSET 2), gen_random_uuid(), 'PO11111', 'Ship003'),
       ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 3), (SELECT seller_id FROM seller_party LIMIT 1 OFFSET 3), gen_random_uuid(), 'PO22222', 'Ship004');

-- Inserting into customer_party_purchase_orders
INSERT INTO customer_party_purchase_orders (customer_party_customer_id, purchase_orders_referenceuuid)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 0), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 0)),
       ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 0), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 1)), -- Second for Ship001
       ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 1), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 2)),
       ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 2), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 3)),
       ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 3), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 4));

-- Inserting into purchase_order_order_lines
INSERT INTO purchase_order_order_lines (order_lines_line_number, purchase_order_referenceuuid)
VALUES ((SELECT line_number FROM order_line LIMIT 1 OFFSET 0), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 0)),
       ((SELECT line_number FROM order_line LIMIT 1 OFFSET 1), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 1)), -- Second for Ship001
       ((SELECT line_number FROM order_line LIMIT 1 OFFSET 2), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 2)),
       ((SELECT line_number FROM order_line LIMIT 1 OFFSET 3), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 3)),
       ((SELECT line_number FROM order_line LIMIT 1 OFFSET 4), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 4));

-- Inserting into dock_operation
INSERT INTO dock_operation (status, arrival_time, departure_time, bunker_operation_bunker_operation_id, inspection_operation_inspection_operation_id, ship_ship_number)
VALUES (0, '2024-09-25 08:00:00', '2024-09-25 10:00:00', 1, 1, 'Ship001'),
       (1, '2024-09-26 10:00:00', '2024-09-26 12:00:00', 2, 2, 'Ship002'),
       (2, '2024-09-27 13:00:00', '2024-09-27 15:00:00', 3, 3, 'Ship003'),
       (3, '2024-09-28 15:00:00', '2024-09-28 17:00:00', 4, 4, 'Ship004'),
       (0, '2024-09-29 17:00:00', '2024-09-29 19:00:00', 5, 5, 'Ship005');

-- Inserting into ship_dock_operations
INSERT INTO ship_dock_operations (dock_operations_dock_operation_id, ship_ship_number)
VALUES (1, 'Ship001'),
       (2, 'Ship002'),
       (3, 'Ship003'),
       (4, 'Ship004'),
       (5, 'Ship005');

-- Inserting into ship_purchase_orders
INSERT INTO ship_purchase_orders (purchase_orders_referenceuuid, ship_ship_number)
VALUES ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 0), 'Ship001'),
       ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 1), 'Ship001'), -- Second for Ship001
       ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 2), 'Ship002'),
       ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 3), 'Ship003'),
       ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 4), 'Ship004');
