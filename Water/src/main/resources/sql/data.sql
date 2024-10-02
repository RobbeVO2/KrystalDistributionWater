-- Inserting into bunker_operation
INSERT INTO bunker_operation (start_time, end_time) VALUES ('08:00:00', '10:00:00');
INSERT INTO bunker_operation (start_time, end_time) VALUES ('10:00:00', '12:00:00');
INSERT INTO bunker_operation (start_time, end_time) VALUES ('13:00:00', '15:00:00');
INSERT INTO bunker_operation (start_time, end_time) VALUES ('15:00:00', '17:00:00');

-- Inserting into customer_party
INSERT INTO customer_party (customer_id, address, name) VALUES (gen_random_uuid(), '123 Main St', 'Customer A');
INSERT INTO customer_party (customer_id, address, name) VALUES (gen_random_uuid(), '456 Oak St', 'Customer B');
INSERT INTO customer_party (customer_id, address, name) VALUES (gen_random_uuid(), '789 Pine St', 'Customer C');
INSERT INTO customer_party (customer_id, address, name) VALUES (gen_random_uuid(), '321 Birch St', 'Customer D');

-- Inserting into inspection_operation
INSERT INTO inspection_operation (start_time, end_time) VALUES ('2024-09-25 08:00:00', '2024-09-25 10:00:00');
INSERT INTO inspection_operation (start_time, end_time) VALUES ('2024-09-26 10:00:00', '2024-09-26 12:00:00');
INSERT INTO inspection_operation (start_time, end_time) VALUES ('2024-09-27 13:00:00', '2024-09-27 15:00:00');
INSERT INTO inspection_operation (start_time, end_time) VALUES ('2024-09-28 15:00:00', '2024-09-28 17:00:00');

-- Inserting into dock_operation
INSERT INTO dock_operation (status, arrival_time, departure_time, bunker_operation_bunker_operation_id, inspection_operation_inspection_operation_id)
VALUES (0, '2024-09-25 08:00:00', '2024-09-25 10:00:00', 1, 1);
INSERT INTO dock_operation (status, arrival_time, departure_time, bunker_operation_bunker_operation_id, inspection_operation_inspection_operation_id)
VALUES (1, '2024-09-26 10:00:00', '2024-09-26 12:00:00', 2, 2);
INSERT INTO dock_operation (status, arrival_time, departure_time, bunker_operation_bunker_operation_id, inspection_operation_inspection_operation_id)
VALUES (2, '2024-09-27 13:00:00', '2024-09-27 15:00:00', 3, 3);
INSERT INTO dock_operation (status, arrival_time, departure_time, bunker_operation_bunker_operation_id, inspection_operation_inspection_operation_id)
VALUES (3, '2024-09-28 15:00:00', '2024-09-28 17:00:00', 4, 4);

-- Inserting into material
INSERT INTO material (description, material_type, storage_price, selling_price)
VALUES
    ('sand', 'SD', 0.85, 6.5),
    ('betoniet', 'BNT', 1.8, 30.0),
    ('gips', 'GP', 1, 13.0),
    ('ijzererts', 'FE', 5, 110.0),
    ('cement', 'CT', 3, 95.0),
    ('petcoke', 'PC', 10, 210.0),
    ('slak', 'SK', 7, 160.0);


-- Inserting into order_line
INSERT INTO order_line (quantity, material_material_id)
VALUES (10, (SELECT material_id FROM material LIMIT 1 OFFSET 0));
INSERT INTO order_line (quantity, material_material_id)
VALUES (20, (SELECT material_id FROM material LIMIT 1 OFFSET 1));
INSERT INTO order_line (quantity, material_material_id)
VALUES (15, (SELECT material_id FROM material LIMIT 1 OFFSET 2));
INSERT INTO order_line (quantity, material_material_id)
VALUES (25, (SELECT material_id FROM material LIMIT 1 OFFSET 3));

-- Inserting into purchase_order
INSERT INTO purchase_order (customer_party_customer_id, referenceuuid, po_nr, vessel_nr)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 0), gen_random_uuid(), 'PO12345', 'Vessel001');
INSERT INTO purchase_order (customer_party_customer_id, referenceuuid, po_nr, vessel_nr)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 1), gen_random_uuid(), 'PO67890', 'Vessel002');
INSERT INTO purchase_order (customer_party_customer_id, referenceuuid, po_nr, vessel_nr)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 2), gen_random_uuid(), 'PO11111', 'Vessel003');
INSERT INTO purchase_order (customer_party_customer_id, referenceuuid, po_nr, vessel_nr)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 3), gen_random_uuid(), 'PO22222', 'Vessel004');

-- Inserting into customer_party_purchase_orders
INSERT INTO customer_party_purchase_orders (customer_party_customer_id, purchase_orders_referenceuuid)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 0), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 0));
INSERT INTO customer_party_purchase_orders (customer_party_customer_id, purchase_orders_referenceuuid)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 1), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 1));
INSERT INTO customer_party_purchase_orders (customer_party_customer_id, purchase_orders_referenceuuid)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 2), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 2));
INSERT INTO customer_party_purchase_orders (customer_party_customer_id, purchase_orders_referenceuuid)
VALUES ((SELECT customer_id FROM customer_party LIMIT 1 OFFSET 3), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 3));

-- Inserting into purchase_order_order_lines
INSERT INTO purchase_order_order_lines (order_lines_line_number, purchase_order_referenceuuid)
VALUES ((SELECT line_number FROM order_line LIMIT 1 OFFSET 0), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 0));
INSERT INTO purchase_order_order_lines (order_lines_line_number, purchase_order_referenceuuid)
VALUES ((SELECT line_number FROM order_line LIMIT 1 OFFSET 1), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 1));
INSERT INTO purchase_order_order_lines (order_lines_line_number, purchase_order_referenceuuid)
VALUES ((SELECT line_number FROM order_line LIMIT 1 OFFSET 2), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 2));
INSERT INTO purchase_order_order_lines (order_lines_line_number, purchase_order_referenceuuid)
VALUES ((SELECT line_number FROM order_line LIMIT 1 OFFSET 3), (SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 3));

-- Inserting into ship
INSERT INTO ship (dock_operation_dock_operation_id, ship_number)
VALUES (1, 'Ship001');
INSERT INTO ship (dock_operation_dock_operation_id, ship_number)
VALUES (2, 'Ship002');
INSERT INTO ship (dock_operation_dock_operation_id, ship_number)
VALUES (3, 'Ship003');
INSERT INTO ship (dock_operation_dock_operation_id, ship_number)
VALUES (4, 'Ship004');

-- Inserting into ship_purchase_order
INSERT INTO ship_purchase_order (purchase_order_referenceuuid, ship_ship_number)
VALUES ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 0), 'Ship001');
INSERT INTO ship_purchase_order (purchase_order_referenceuuid, ship_ship_number)
VALUES ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 1), 'Ship002');
INSERT INTO ship_purchase_order (purchase_order_referenceuuid, ship_ship_number)
VALUES ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 2), 'Ship003');
INSERT INTO ship_purchase_order (purchase_order_referenceuuid, ship_ship_number)
VALUES ((SELECT referenceuuid FROM purchase_order LIMIT 1 OFFSET 3), 'Ship004');
