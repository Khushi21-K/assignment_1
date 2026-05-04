-- ─────────────────────────────────────
-- Q1: Inventory + InventoryDetails Data
-- ─────────────────────────────────────
INSERT INTO inventory (purchase_dt, cost) VALUES ('2024-01-15', 1200.00);
INSERT INTO inventory (purchase_dt, cost) VALUES ('2024-03-20', 850.50);
INSERT INTO inventory (purchase_dt, cost) VALUES ('2024-07-10', 3000.00);
INSERT INTO inventory (purchase_dt, cost) VALUES ('2024-09-05', 450.75);
INSERT INTO inventory (purchase_dt, cost) VALUES ('2024-11-22', 5200.00);

INSERT INTO inventory_details (inventory_id, inventory_details) VALUES (1, 'Batch A - Electronics - 200 units');
INSERT INTO inventory_details (inventory_id, inventory_details) VALUES (2, 'Batch B - Furniture - 50 units');
INSERT INTO inventory_details (inventory_id, inventory_details) VALUES (3, 'Batch C - Machinery - 10 units');
INSERT INTO inventory_details (inventory_id, inventory_details) VALUES (4, 'Batch D - Stationery - 500 units');
INSERT INTO inventory_details (inventory_id, inventory_details) VALUES (5, 'Batch E - Raw Materials - 1000 units');

-- ─────────────────────────────────────
-- Q2: Devices Data
-- ─────────────────────────────────────
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.1', 'Router - Main Gateway', TRUE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.2', 'Switch - Floor 2', FALSE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.3', 'Firewall - Core Security', TRUE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.4', 'Access Point - Lobby', FALSE);
INSERT INTO devices (device_ip, device_details, config_changed) VALUES ('192.168.1.5', 'Server - Database Node', TRUE);

-- ─────────────────────────────────────
-- Q3: Posts Data
-- ─────────────────────────────────────
INSERT INTO posts (post_by, post_dt, post_details) VALUES ('Alice', '2024-05-01 10:00:00', 'Just joined this amazing platform!');
INSERT INTO posts (post_by, post_dt, post_details) VALUES ('Bob', '2024-06-15 14:30:00', 'Hello everyone, great to be here.');
INSERT INTO posts (post_by, post_dt, post_details) VALUES ('Charlie', '2024-07-22 09:15:00', 'Loving the features on this app.');
INSERT INTO posts (post_by, post_dt, post_details) VALUES ('Diana', '2024-08-10 18:45:00', 'Shoutout to the dev team, great work!');
INSERT INTO posts (post_by, post_dt, post_details) VALUES ('Eve', '2024-09-30 12:00:00', 'Anyone else here from Mumbai?');
INSERT INTO posts (post_by, post_dt, post_details) VALUES ('Frank', '2024-10-05 08:20:00', 'Morning folks, have a great day!');
