-- ============================================================
-- Catering demo data for PostgreSQL
-- Purpose: 鎻掑叆椁愰ギ婕旂ず鏁版嵁
-- ============================================================

-- ------------------------------------------------------------
-- 椁愭鏁版嵁锛?寮狅級
-- ------------------------------------------------------------
INSERT INTO catering_tables (table_id, table_no, area, capacity, status) VALUES (1, 'A01', '澶у巺', 2, '绌洪棽');
INSERT INTO catering_tables (table_id, table_no, area, capacity, status) VALUES (2, 'A02', '澶у巺', 4, '绌洪棽');
INSERT INTO catering_tables (table_id, table_no, area, capacity, status) VALUES (3, 'A03', '澶у巺', 2, '绌洪棽');
INSERT INTO catering_tables (table_id, table_no, area, capacity, status) VALUES (4, 'A04', '澶у巺', 4, '绌洪棽');
INSERT INTO catering_tables (table_id, table_no, area, capacity, status) VALUES (5, 'A05', '澶у巺', 3, '绌洪棽');
INSERT INTO catering_tables (table_id, table_no, area, capacity, status) VALUES (6, 'B01', '鍖呴棿', 8, '绌洪棽');
INSERT INTO catering_tables (table_id, table_no, area, capacity, status) VALUES (7, 'B02', '鍖呴棿', 10, '绌洪棽');
INSERT INTO catering_tables (table_id, table_no, area, capacity, status) VALUES (8, 'C01', '闇插彴', 6, '绌洪棽');

-- ------------------------------------------------------------
-- 鑿滃搧鏁版嵁锛?5閬擄級
-- ------------------------------------------------------------
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (1, '楹诲﹩璞嗚厫', '宸濊彍', '鐑彍', 28.00, 15.00, TRUE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (2, '姘寸叜楸?, '宸濊彍', '鐑彍', 68.00, 35.00, TRUE, TRUE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (3, '鍥為攨鑲?, '宸濊彍', '鐑彍', 38.00, 20.00, TRUE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (4, '鐧藉垏楦?, '绮よ彍', '鍑夎彍', 58.00, 30.00, FALSE, TRUE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (5, '钂搁矆楸?, '绮よ彍', '鐑彍', 88.00, 45.00, FALSE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (6, '铏鹃ズ', '绮よ彍', '鐐瑰績', 32.00, 18.00, FALSE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (7, '鍓佹楸煎ご', '婀樿彍', '鐑彍', 78.00, 40.00, TRUE, TRUE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (8, '灏忕倰榛勭墰鑲?, '婀樿彍', '鐑彍', 48.00, 25.00, TRUE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (9, '绯栭唻椴ら奔', '椴佽彍', '鐑彍', 52.00, 28.00, FALSE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (10, '涓滃潯鑲?, '姹熸禉鑿?, '鐑彍', 48.00, 25.00, FALSE, TRUE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (11, '榫欎簳铏句粊', '姹熸禉鑿?, '鐑彍', 68.00, 35.00, FALSE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (12, '鏌犳鑼?, '楗搧', '鑼堕ギ', 12.00, 5.00, FALSE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (13, '閰告姹?, '楗搧', '浼犵粺楗搧', 8.00, 3.00, FALSE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (14, '鑺掓灉甯冧竵', '鐢滅偣', '甯冧竵', 15.00, 7.00, FALSE, FALSE, '鍦ㄥ敭');
INSERT INTO catering_dishes (dish_id, dish_name, category, sub_category, price, cost, is_spicy, is_signature, status) VALUES (15, '绾㈣眴鍙岀毊濂?, '鐢滅偣', '濂跺埗鍝?, 18.00, 8.00, FALSE, FALSE, '鍦ㄥ敭');

-- ------------------------------------------------------------
-- 璁㈠崟鏁版嵁锛?0鏉★紝瑕嗙洊2026-05-01 鑷?2026-06-20锛?-- ------------------------------------------------------------
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (1, 'CY20260501001', 1, '2026-05-01 11:30:00', '鍫傞', 2, 66.00, 0.00, 66.00, '寰俊', '2026-05-01 12:15:00', '宸插畬鎴?, '鐜嬫湇鍔″憳', '鐢熸棩鑱氶');
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (2, 'CY20260503001', NULL, '2026-05-03 12:15:00', '澶栧崠', 1, 100.00, 0.00, 100.00, '鏀粯瀹?, '2026-05-03 12:20:00', '宸插畬鎴?, NULL, NULL);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (3, 'CY20260505001', 6, '2026-05-05 18:30:00', '鍫傞', 6, 224.00, 24.00, 200.00, '閾惰鍗?, '2026-05-05 19:40:00', '宸插畬鎴?, '鏉庢湇鍔″憳', '鍟嗗姟瀹磋');
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (4, 'CY20260507001', 2, '2026-05-07 12:00:00', '鍫傞', 3, 68.00, 0.00, 68.00, '寰俊', '2026-05-07 12:30:00', '宸插畬鎴?, '寮犳湇鍔″憳', NULL);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (5, 'CY20260509001', NULL, '2026-05-09 19:00:00', '鎵撳寘', 2, 116.00, 6.00, 110.00, '鏀粯瀹?, '2026-05-09 19:10:00', '宸插畬鎴?, '璧垫湇鍔″憳', '鍔犳€?);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (6, 'CY20260511001', 7, '2026-05-11 11:45:00', '鍫傞', 8, 156.00, 0.00, 156.00, '鐜伴噾', '2026-05-11 13:00:00', '宸插畬鎴?, '鐜嬫湇鍔″憳', '瀹跺涵鑱氶');
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (7, 'CY20260513001', NULL, '2026-05-13 12:30:00', '澶栧崠', 1, 80.00, 0.00, 80.00, '寰俊', '2026-05-13 12:40:00', '宸插畬鎴?, NULL, NULL);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (8, 'CY20260515001', 3, '2026-05-15 18:00:00', '鍫傞', 2, 56.00, 0.00, 56.00, '鏀粯瀹?, '2026-05-15 18:45:00', '宸插畬鎴?, '寮犳湇鍔″憳', NULL);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (9, 'CY20260517001', 8, '2026-05-17 13:00:00', '鍫傞', 5, 170.00, 0.00, 170.00, '閾惰鍗?, '2026-05-17 14:20:00', '宸插畬鎴?, '鏉庢湇鍔″憳', '鏈嬪弸鑱氫細');
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (10, 'CY20260519001', NULL, '2026-05-19 12:10:00', '鎵撳寘', 1, 126.00, 0.00, 126.00, '寰俊', '2026-05-19 12:20:00', '宸插畬鎴?, '璧垫湇鍔″憳', '鍏徃璁㈤');
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (11, 'CY20260521001', 1, '2026-05-21 19:15:00', '鍫傞', 2, 130.00, 10.00, 120.00, '鏀粯瀹?, '2026-05-21 20:00:00', '宸插畬鎴?, '璧垫湇鍔″憳', '绾康鏃?);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (12, 'CY20260523001', 4, '2026-05-23 11:50:00', '鍫傞', 3, 79.00, 0.00, 79.00, '鐜伴噾', '2026-05-23 12:30:00', '宸插畬鎴?, '寮犳湇鍔″憳', NULL);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (13, 'CY20260525001', NULL, '2026-05-25 18:45:00', '澶栧崠', 1, 126.00, 0.00, 126.00, '寰俊', '2026-05-25 18:55:00', '宸插畬鎴?, NULL, NULL);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (14, 'CY20260527001', 2, '2026-05-27 12:20:00', '鍫傞', 2, 60.00, 0.00, 60.00, '鏀粯瀹?, '2026-05-27 12:50:00', '宸插畬鎴?, '鏉庢湇鍔″憳', NULL);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (15, 'CY20260529001', 6, '2026-05-29 19:30:00', '鍫傞', 6, 194.00, 14.00, 180.00, '閾惰鍗?, '2026-05-29 21:00:00', '宸插畬鎴?, '鐜嬫湇鍔″憳', '瀹㈡埛鎷涘緟');
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (16, 'CY20260602001', NULL, '2026-06-02 12:05:00', '鎵撳寘', 1, 74.00, 0.00, 74.00, '寰俊', '2026-06-02 12:15:00', '宸插畬鎴?, '璧垫湇鍔″憳', '鍔犳€?);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (17, 'CY20260605001', 5, '2026-06-05 18:20:00', '鍫傞', 2, 100.00, 0.00, 100.00, '鏀粯瀹?, '2026-06-05 18:30:00', '宸查€€娆?, '寮犳湇鍔″憳', '鑿滃搧璐ㄩ噺闂閫€娆?);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (18, 'CY20260608001', 3, '2026-06-08 11:40:00', '鍫傞', 2, 92.00, 0.00, 92.00, '鐜伴噾', '2026-06-08 12:20:00', '宸插畬鎴?, '鏉庢湇鍔″憳', NULL);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (19, 'CY20260612001', NULL, '2026-06-12 19:10:00', '澶栧崠', 1, 108.00, 0.00, 108.00, '寰俊', '2026-06-12 19:20:00', '宸查€€娆?, NULL, '瓒呮椂鏈彇椁愰€€娆?);
INSERT INTO catering_orders (order_id, order_no, table_id, order_time, order_type, customer_count, total_amount, discount_amount, actual_amount, pay_type, pay_time, status, waiter_name, remark) VALUES (20, 'CY20260618001', 7, '2026-06-18 12:25:00', '鍫傞', 10, 142.00, 12.00, 130.00, '閾惰鍗?, '2026-06-18 13:30:00', '宸插畬鎴?, '鐜嬫湇鍔″憳', '鍥㈤槦鍥㈠缓');

-- ------------------------------------------------------------
-- 璁㈠崟鏄庣粏鏁版嵁锛?7鏉★紝姣忓崟1-3涓彍鍝侊級
-- ------------------------------------------------------------
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (1, 1, 1, 1, 28.00, 28.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (2, 1, 3, 1, 38.00, 38.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (3, 2, 2, 1, 68.00, 68.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (4, 2, 6, 1, 32.00, 32.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (5, 3, 4, 1, 58.00, 58.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (6, 3, 5, 1, 88.00, 88.00, '涓嶈钁?);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (7, 3, 7, 1, 78.00, 78.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (8, 4, 9, 1, 52.00, 52.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (9, 4, 13, 2, 8.00, 16.00, '灏戝啺');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (10, 5, 10, 1, 48.00, 48.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (11, 5, 11, 1, 68.00, 68.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (12, 6, 8, 1, 48.00, 48.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (13, 6, 7, 1, 78.00, 78.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (14, 6, 14, 2, 15.00, 30.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (15, 7, 1, 2, 28.00, 56.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (16, 7, 12, 2, 12.00, 24.00, '灏戠硸');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (17, 8, 3, 1, 38.00, 38.00, '涓嶈钂?);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (18, 8, 15, 1, 18.00, 18.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (19, 9, 5, 1, 88.00, 88.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (20, 9, 4, 1, 58.00, 58.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (21, 9, 13, 3, 8.00, 24.00, '灏戝啺');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (22, 10, 8, 1, 48.00, 48.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (23, 10, 7, 1, 78.00, 78.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (24, 11, 2, 1, 68.00, 68.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (25, 11, 3, 1, 38.00, 38.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (26, 11, 12, 2, 12.00, 24.00, '灏戝啺');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (27, 12, 6, 2, 32.00, 64.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (28, 12, 14, 1, 15.00, 15.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (29, 13, 7, 1, 78.00, 78.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (30, 13, 8, 1, 48.00, 48.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (31, 14, 9, 1, 52.00, 52.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (32, 14, 13, 1, 8.00, 8.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (33, 15, 4, 1, 58.00, 58.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (34, 15, 5, 1, 88.00, 88.00, '涓嶈棣欒彍');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (35, 15, 10, 1, 48.00, 48.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (36, 16, 3, 1, 38.00, 38.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (37, 16, 15, 2, 18.00, 36.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (38, 17, 2, 1, 68.00, 68.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (39, 17, 6, 1, 32.00, 32.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (40, 18, 1, 1, 28.00, 28.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (41, 18, 9, 1, 52.00, 52.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (42, 18, 12, 1, 12.00, 12.00, '灏戠硸');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (43, 19, 7, 1, 78.00, 78.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (44, 19, 14, 2, 15.00, 30.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (45, 20, 8, 1, 48.00, 48.00, '鍔犺荆');
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (46, 20, 7, 1, 78.00, 78.00, NULL);
INSERT INTO catering_order_items (item_id, order_id, dish_id, quantity, unit_price, amount, remark) VALUES (47, 20, 13, 2, 8.00, 16.00, '灏戝啺');
