--
-- PostgreSQL database dump
--


-- Dumped from database version 17.10 (Debian 17.10-1.pgdg12+1)
-- Dumped by pg_dump version 17.10 (Debian 17.10-1.pgdg12+1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Data for Name: customers; Type: TABLE DATA; Schema: public; Owner: supersonic_user
--

INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (1, '寮犱笁', '鐢?, '鍖椾含', '閲戝崱', '2024-01-15');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (2, '鏉庡洓', '濂?, '涓婃捣', '閽荤煶', '2024-02-20');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (3, '鐜嬩簲', '鐢?, '骞垮窞', '閾跺崱', '2024-03-10');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (4, '璧靛叚', '濂?, '娣卞湷', '鏅€?, '2024-04-05');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (5, '瀛欎竷', '濂?, '鏉窞', '閲戝崱', '2024-05-18');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (6, '鍛ㄥ叓', '鐢?, '鎴愰兘', '鏅€?, '2024-06-01');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (7, '鍚翠節', '鐢?, '鍖椾含', '閽荤煶', '2024-06-15');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (8, '閮戝崄', '濂?, '涓婃捣', '閾跺崱', '2024-07-01');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (9, '鍐崄涓€', '濂?, '骞垮窞', '鏅€?, '2024-07-20');
INSERT INTO public.mall_customers (customer_id, customer_name, gender, city, level, register_date) VALUES (10, '闄堝崄浜?, '鐢?, '娣卞湷', '閲戝崱', '2024-08-01');


--
-- Data for Name: orders; Type: TABLE DATA; Schema: public; Owner: supersonic_user
--

INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (1, 'SO202501010001', 1, '2026-05-29', 8999.00, 500.00, 'NEWYEAR500', 8499.00, '寰俊', '2026-05-29 10:00:00', '宸插畬鎴?, '寮犱笁', '13800000001', '鍖椾含甯傛湞闃冲尯鏈涗含SOHO A搴?201', '椤轰赴閫熻繍', 'SF12345678901', '2026-05-30 09:00:00', '2026-06-01 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (2, 'SO202501020001', 2, '2026-05-30', 11398.00, 0.00, NULL, 11398.00, '鏀粯瀹?, '2026-05-30 10:00:00', '宸插畬鎴?, '鏉庡洓', '13900000002', '涓婃捣甯傛郸涓滄柊鍖洪檰瀹跺槾鐜矾1000鍙锋亽鐢熼摱琛屽ぇ鍘?, '浜笢鐗╂祦', 'JD98765432101', '2026-05-31 09:00:00', '2026-06-02 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (3, 'SO202501030001', 3, '2026-05-31', 6999.00, 200.00, 'VIP200', 6799.00, '寰俊', '2026-05-31 10:00:00', '宸插畬鎴?, '鐜嬩簲', '13700000003', '骞垮窞甯傚ぉ娌冲尯澶╂渤璺?85鍙峰お鍙ゆ眹', '涓€氬揩閫?, 'ZT55667788901', '2026-06-01 09:00:00', '2026-06-03 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (4, 'SO202501040001', 4, '2026-06-01', 1499.00, 0.00, NULL, 1499.00, '閾惰鍗?, '2026-06-01 10:00:00', '宸查€€娆?, '璧靛叚', '13600000004', '娣卞湷甯傚崡灞卞尯绉戞妧鍥崡璺繁鍦虫咕绉戞妧鐢熸€佸洯', '鐢抽€氬揩閫?, 'ST99887766501', '2026-06-02 09:00:00', '2026-06-04 15:00:00', 8.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (5, 'SO202501050001', 5, '2026-06-02', 3298.00, 329.80, '10PERCENT', 2968.20, '鏀粯瀹?, '2026-06-02 10:00:00', '宸插畬鎴?, '瀛欎竷', '13500000005', '鏉窞甯傝タ婀栧尯鏂囦笁璺?78鍙峰崕鏄熸椂浠ｅ箍鍦?, '鍦嗛€氶€熼€?, 'YT11223344501', '2026-06-03 09:00:00', '2026-06-05 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (6, 'SO202501060001', 6, '2026-06-03', 799.00, 0.00, NULL, 799.00, '寰俊', '2026-06-03 10:00:00', '宸插畬鎴?, '鍛ㄥ叓', '13400000006', '鎴愰兘甯傛渚尯澶╁簻澶ч亾涓688鍙峰ぇ婧愬浗闄呬腑蹇?, '闊佃揪蹇€?, 'YD44556677801', '2026-06-04 09:00:00', '2026-06-06 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (7, 'SO202501070001', 7, '2026-06-04', 19999.00, 1999.90, 'VIP1999', 17999.10, '閾惰鍗?, '2026-06-04 10:00:00', '宸插畬鎴?, '鍚翠節', '13300000007', '鍖椾含甯傛捣娣€鍖轰腑鍏虫潙澶ц1鍙蜂腑鍏虫潙姊︽兂瀹為獙瀹?, '椤轰赴閫熻繍', 'SF99887766501', '2026-06-05 09:00:00', '2026-06-07 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (8, 'SO202501080001', 8, '2026-06-05', 1099.00, 100.00, 'SPORTS100', 999.00, '寰俊', '2026-06-05 10:00:00', '宸插畬鎴?, '閮戝崄', '13200000008', '涓婃捣甯傚緪姹囧尯铏规ˉ璺?鍙锋腐姹囨亽闅嗗箍鍦?, '涓€氬揩閫?, 'ZT12332145601', '2026-06-06 09:00:00', '2026-06-08 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (9, 'SO202501090001', 9, '2026-06-06', 1590.00, 0.00, NULL, 1590.00, '鏀粯瀹?, '2026-06-06 10:00:00', '宸插畬鎴?, '鍐崄涓€', '13100000009', '骞垮窞甯傝秺绉€鍖哄寳浜矾168鍙风菠娴蜂话蹇犳眹', '鍦嗛€氶€熼€?, 'YT55443322101', '2026-06-07 09:00:00', '2026-06-09 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (10, 'SO202501100001', 1, '2026-06-07', 1899.00, 0.00, NULL, 1899.00, '寰俊', '2026-06-07 10:00:00', '宸插畬鎴?, '寮犱笁', '13800000001', '鍖椾含甯傛湞闃冲尯鏈涗含SOHO A搴?201', '椤轰赴閫熻繍', 'SF11122233301', '2026-06-08 09:00:00', '2026-06-10 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (11, 'SO202501110001', 2, '2026-06-08', 1999.00, 399.80, 'BEAUTY20', 1599.20, '鏀粯瀹?, '2026-06-08 10:00:00', '宸插畬鎴?, '鏉庡洓', '13900000002', '涓婃捣甯傛郸涓滄柊鍖洪檰瀹跺槾鐜矾1000鍙锋亽鐢熼摱琛屽ぇ鍘?, '浜笢鐗╂祦', 'JD11122233301', '2026-06-09 09:00:00', '2026-06-11 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (12, 'SO202501120001', 3, '2026-06-09', 2299.00, 0.00, NULL, 2299.00, '閾惰鍗?, '2026-06-09 10:00:00', '宸插畬鎴?, '鐜嬩簲', '13700000003', '骞垮窞甯傚ぉ娌冲尯澶╂渤璺?85鍙峰お鍙ゆ眹', '涓€氬揩閫?, 'ZT99988877701', '2026-06-10 09:00:00', '2026-06-12 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (13, 'SO202501130001', 4, '2026-06-10', 99.00, 9.90, 'FOOD10', 89.10, '寰俊', '2026-06-10 10:00:00', '宸插畬鎴?, '璧靛叚', '13600000004', '娣卞湷甯傚崡灞卞尯绉戞妧鍥崡璺繁鍦虫咕绉戞妧鐢熸€佸洯', '鐢抽€氬揩閫?, 'ST77766655501', '2026-06-11 09:00:00', '2026-06-13 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (14, 'SO202501140001', 5, '2026-06-11', 2499.00, 0.00, NULL, 2499.00, '鏀粯瀹?, '2026-06-11 10:00:00', '宸插畬鎴?, '瀛欎竷', '13500000005', '鏉窞甯傝タ婀栧尯鏂囦笁璺?78鍙峰崕鏄熸椂浠ｅ箍鍦?, '鍦嗛€氶€熼€?, 'YT77788899901', '2026-06-12 09:00:00', '2026-06-14 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (18, 'SO202501180001', 9, '2026-06-15', 9499.00, 0.00, NULL, 9499.00, '寰俊', '2026-06-15 10:00:00', '宸查€€娆?, '鍐崄涓€', '13100000009', '骞垮窞甯傝秺绉€鍖哄寳浜矾168鍙风菠娴蜂话蹇犳眹', NULL, NULL, NULL, NULL, 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (15, 'SO202501150001', 6, '2026-06-12', 10999.00, 500.00, 'VIP500', 10499.00, '閾惰鍗?, '2026-06-12 10:00:00', '宸插畬鎴?, '鍛ㄥ叓', '13400000006', '鎴愰兘甯傛渚尯澶╁簻澶ч亾涓688鍙峰ぇ婧愬浗闄呬腑蹇?, '闊佃揪蹇€?, 'YD33344455501', '2026-06-13 09:00:00', '2026-06-15 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (16, 'SO202501160001', 7, '2026-06-13', 8898.00, 0.00, NULL, 8898.00, '寰俊', '2026-06-13 10:00:00', '宸插畬鎴?, '鍚翠節', '13300000007', '鍖椾含甯傛捣娣€鍖轰腑鍏虫潙澶ц1鍙蜂腑鍏虫潙姊︽兂瀹為獙瀹?, '椤轰赴閫熻繍', 'SF44455566601', '2026-06-14 09:00:00', '2026-06-16 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (17, 'SO202501170001', 8, '2026-06-14', 4999.00, 0.00, NULL, 4999.00, '鏀粯瀹?, '2026-06-14 10:00:00', '宸插畬鎴?, '閮戝崄', '13200000008', '涓婃捣甯傚緪姹囧尯铏规ˉ璺?鍙锋腐姹囨亽闅嗗箍鍦?, '涓€氬揩閫?, 'ZT66677788801', '2026-06-15 09:00:00', '2026-06-17 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (19, 'SO202501190001', 10, '2026-06-16', 999.00, 50.00, 'NIKE50', 949.00, '閾惰鍗?, '2026-06-16 10:00:00', '宸插畬鎴?, '闄堝崄浜?, '13000000010', '娣卞湷甯傜鐢板尯绂忓崕涓夎矾鍗撹秺涓栫邯涓績', '鍦嗛€氶€熼€?, 'YT99900011101', '2026-06-17 09:00:00', '2026-06-19 15:00:00', 0.00);
INSERT INTO public.mall_orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (20, 'SO202501200001', 2, '2026-06-17', 15998.00, 1599.80, 'DIAMOND10', 14398.20, '鏀粯瀹?, '2026-06-17 10:00:00', '宸插畬鎴?, '鏉庡洓', '13900000002', '涓婃捣甯傛郸涓滄柊鍖洪檰瀹跺槾鐜矾1000鍙锋亽鐢熼摱琛屽ぇ鍘?, '浜笢鐗╂祦', 'JD88899900001', '2026-06-18 09:00:00', '2026-06-20 15:00:00', 0.00);


--
-- Data for Name: products; Type: TABLE DATA; Schema: public; Owner: supersonic_user
--

INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (1, 'iPhone 15 Pro', '鎵嬫満鏁扮爜', 'Apple', 8999.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (2, 'MacBook Air M3', '鐢佃剳鍔炲叕', 'Apple', 9499.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (3, 'AirPods Pro 2', '鎵嬫満鏁扮爜', 'Apple', 1899.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (4, '鍗庝负 Mate 60 Pro', '鎵嬫満鏁扮爜', '鍗庝负', 6999.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (5, '鎴村皵 27瀵告樉绀哄櫒', '鐢佃剳鍔炲叕', 'Dell', 2499.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (6, '绱㈠凹 WH-1000XM5', '鎵嬫満鏁扮爜', 'Sony', 2299.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (7, '缃楁妧 MX Master 3S', '鐢佃剳鍔炲叕', 'Logitech', 799.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (8, 'Nike Air Max 270', '杩愬姩鎴峰', 'Nike', 999.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (9, 'Adidas Ultraboost', '杩愬姩鎴峰', 'Adidas', 1099.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (10, 'SK-II 绁炰粰姘?, '缇庡涓姢', 'SK-II', 1590.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (11, '娴疯摑涔嬭皽闈㈤湝', '缇庡涓姢', 'La Mer', 1999.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (12, '鑱旀兂 ThinkPad X1', '鐢佃剳鍔炲叕', 'Lenovo', 10999.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (13, '灏忕背 14 Pro', '鎵嬫満鏁扮爜', '灏忕背', 4999.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (14, '鍐滃か灞辨硥鐭挎硥姘?, '椋熷搧楗枡', '鍐滃か灞辨硥', 2.00);
INSERT INTO public.mall_products (product_id, product_name, category, brand, unit_price) VALUES (15, '涓夊彧鏉鹃紶鍧氭灉绀肩洅', '椋熷搧楗枡', '涓夊彧鏉鹃紶', 99.00);


--
-- Data for Name: order_items; Type: TABLE DATA; Schema: public; Owner: supersonic_user
--

INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (1, 1, 1, 1, 8999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (2, 2, 2, 1, 9499.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (3, 2, 3, 1, 1899.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (4, 3, 4, 1, 6999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (5, 4, 8, 1, 999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (6, 4, 14, 1, 2.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (7, 5, 6, 1, 2299.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (8, 5, 8, 1, 999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (9, 6, 7, 1, 799.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (10, 7, 12, 1, 10999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (11, 7, 2, 1, 9499.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (12, 8, 9, 1, 1099.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (13, 9, 10, 1, 1590.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (14, 10, 3, 1, 1899.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (15, 11, 11, 1, 1999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (16, 12, 6, 1, 2299.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (17, 13, 15, 1, 99.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (18, 14, 5, 1, 2499.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (19, 15, 12, 1, 10999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (20, 16, 3, 1, 1899.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (21, 16, 4, 1, 6999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (22, 17, 13, 1, 4999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (23, 18, 2, 1, 9499.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (24, 19, 8, 1, 999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (25, 20, 1, 1, 8999.00);
INSERT INTO public.mall_order_items (item_id, order_id, product_id, quantity, amount) VALUES (26, 20, 4, 1, 6999.00);


--
-- Name: mall_customers_customer_id_seq; Type: SEQUENCE SET; Schema: public; Owner: supersonic_user
--

SELECT pg_catalog.setval('public.mall_customers_customer_id_seq', 1, false);


--
-- Name: mall_order_items_item_id_seq; Type: SEQUENCE SET; Schema: public; Owner: supersonic_user
--

SELECT pg_catalog.setval('public.mall_order_items_item_id_seq', 1, false);


--
-- Name: mall_orders_order_id_seq; Type: SEQUENCE SET; Schema: public; Owner: supersonic_user
--

SELECT pg_catalog.setval('public.mall_orders_order_id_seq', 1, false);


--
-- Name: mall_products_product_id_seq; Type: SEQUENCE SET; Schema: public; Owner: supersonic_user
--

SELECT pg_catalog.setval('public.mall_products_product_id_seq', 1, false);


--
-- PostgreSQL database dump complete
--


