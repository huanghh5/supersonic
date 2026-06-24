--
-- PostgreSQL database dump
--

\restrict bYKCQPtSiazcy5ScYUYzaReI3kirxtLtax9nd8EGrBquzDSKQwVCuYU6bn3vdPb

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

INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (1, '张三', '男', '北京', '金卡', '2024-01-15');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (2, '李四', '女', '上海', '钻石', '2024-02-20');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (3, '王五', '男', '广州', '银卡', '2024-03-10');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (4, '赵六', '女', '深圳', '普通', '2024-04-05');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (5, '孙七', '女', '杭州', '金卡', '2024-05-18');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (6, '周八', '男', '成都', '普通', '2024-06-01');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (7, '吴九', '男', '北京', '钻石', '2024-06-15');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (8, '郑十', '女', '上海', '银卡', '2024-07-01');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (9, '冯十一', '女', '广州', '普通', '2024-07-20');
INSERT INTO public.customers (customer_id, customer_name, gender, city, level, register_date) VALUES (10, '陈十二', '男', '深圳', '金卡', '2024-08-01');


--
-- Data for Name: orders; Type: TABLE DATA; Schema: public; Owner: supersonic_user
--

INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (1, 'SO202501010001', 1, '2026-05-29', 8999.00, 500.00, 'NEWYEAR500', 8499.00, '微信', '2026-05-29 10:00:00', '已完成', '张三', '13800000001', '北京市朝阳区望京SOHO A座1201', '顺丰速运', 'SF12345678901', '2026-05-30 09:00:00', '2026-06-01 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (2, 'SO202501020001', 2, '2026-05-30', 11398.00, 0.00, NULL, 11398.00, '支付宝', '2026-05-30 10:00:00', '已完成', '李四', '13900000002', '上海市浦东新区陆家嘴环路1000号恒生银行大厦', '京东物流', 'JD98765432101', '2026-05-31 09:00:00', '2026-06-02 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (3, 'SO202501030001', 3, '2026-05-31', 6999.00, 200.00, 'VIP200', 6799.00, '微信', '2026-05-31 10:00:00', '已完成', '王五', '13700000003', '广州市天河区天河路385号太古汇', '中通快递', 'ZT55667788901', '2026-06-01 09:00:00', '2026-06-03 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (4, 'SO202501040001', 4, '2026-06-01', 1499.00, 0.00, NULL, 1499.00, '银行卡', '2026-06-01 10:00:00', '已退款', '赵六', '13600000004', '深圳市南山区科技园南路深圳湾科技生态园', '申通快递', 'ST99887766501', '2026-06-02 09:00:00', '2026-06-04 15:00:00', 8.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (5, 'SO202501050001', 5, '2026-06-02', 3298.00, 329.80, '10PERCENT', 2968.20, '支付宝', '2026-06-02 10:00:00', '已完成', '孙七', '13500000005', '杭州市西湖区文三路478号华星时代广场', '圆通速递', 'YT11223344501', '2026-06-03 09:00:00', '2026-06-05 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (6, 'SO202501060001', 6, '2026-06-03', 799.00, 0.00, NULL, 799.00, '微信', '2026-06-03 10:00:00', '已完成', '周八', '13400000006', '成都市武侯区天府大道中段688号大源国际中心', '韵达快递', 'YD44556677801', '2026-06-04 09:00:00', '2026-06-06 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (7, 'SO202501070001', 7, '2026-06-04', 19999.00, 1999.90, 'VIP1999', 17999.10, '银行卡', '2026-06-04 10:00:00', '已完成', '吴九', '13300000007', '北京市海淀区中关村大街1号中关村梦想实验室', '顺丰速运', 'SF99887766501', '2026-06-05 09:00:00', '2026-06-07 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (8, 'SO202501080001', 8, '2026-06-05', 1099.00, 100.00, 'SPORTS100', 999.00, '微信', '2026-06-05 10:00:00', '已完成', '郑十', '13200000008', '上海市徐汇区虹桥路1号港汇恒隆广场', '中通快递', 'ZT12332145601', '2026-06-06 09:00:00', '2026-06-08 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (9, 'SO202501090001', 9, '2026-06-06', 1590.00, 0.00, NULL, 1590.00, '支付宝', '2026-06-06 10:00:00', '已完成', '冯十一', '13100000009', '广州市越秀区北京路168号粤海仰忠汇', '圆通速递', 'YT55443322101', '2026-06-07 09:00:00', '2026-06-09 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (10, 'SO202501100001', 1, '2026-06-07', 1899.00, 0.00, NULL, 1899.00, '微信', '2026-06-07 10:00:00', '已完成', '张三', '13800000001', '北京市朝阳区望京SOHO A座1201', '顺丰速运', 'SF11122233301', '2026-06-08 09:00:00', '2026-06-10 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (11, 'SO202501110001', 2, '2026-06-08', 1999.00, 399.80, 'BEAUTY20', 1599.20, '支付宝', '2026-06-08 10:00:00', '已完成', '李四', '13900000002', '上海市浦东新区陆家嘴环路1000号恒生银行大厦', '京东物流', 'JD11122233301', '2026-06-09 09:00:00', '2026-06-11 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (12, 'SO202501120001', 3, '2026-06-09', 2299.00, 0.00, NULL, 2299.00, '银行卡', '2026-06-09 10:00:00', '已完成', '王五', '13700000003', '广州市天河区天河路385号太古汇', '中通快递', 'ZT99988877701', '2026-06-10 09:00:00', '2026-06-12 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (13, 'SO202501130001', 4, '2026-06-10', 99.00, 9.90, 'FOOD10', 89.10, '微信', '2026-06-10 10:00:00', '已完成', '赵六', '13600000004', '深圳市南山区科技园南路深圳湾科技生态园', '申通快递', 'ST77766655501', '2026-06-11 09:00:00', '2026-06-13 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (14, 'SO202501140001', 5, '2026-06-11', 2499.00, 0.00, NULL, 2499.00, '支付宝', '2026-06-11 10:00:00', '已完成', '孙七', '13500000005', '杭州市西湖区文三路478号华星时代广场', '圆通速递', 'YT77788899901', '2026-06-12 09:00:00', '2026-06-14 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (18, 'SO202501180001', 9, '2026-06-15', 9499.00, 0.00, NULL, 9499.00, '微信', '2026-06-15 10:00:00', '已退款', '冯十一', '13100000009', '广州市越秀区北京路168号粤海仰忠汇', NULL, NULL, NULL, NULL, 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (15, 'SO202501150001', 6, '2026-06-12', 10999.00, 500.00, 'VIP500', 10499.00, '银行卡', '2026-06-12 10:00:00', '已完成', '周八', '13400000006', '成都市武侯区天府大道中段688号大源国际中心', '韵达快递', 'YD33344455501', '2026-06-13 09:00:00', '2026-06-15 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (16, 'SO202501160001', 7, '2026-06-13', 8898.00, 0.00, NULL, 8898.00, '微信', '2026-06-13 10:00:00', '已完成', '吴九', '13300000007', '北京市海淀区中关村大街1号中关村梦想实验室', '顺丰速运', 'SF44455566601', '2026-06-14 09:00:00', '2026-06-16 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (17, 'SO202501170001', 8, '2026-06-14', 4999.00, 0.00, NULL, 4999.00, '支付宝', '2026-06-14 10:00:00', '已完成', '郑十', '13200000008', '上海市徐汇区虹桥路1号港汇恒隆广场', '中通快递', 'ZT66677788801', '2026-06-15 09:00:00', '2026-06-17 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (19, 'SO202501190001', 10, '2026-06-16', 999.00, 50.00, 'NIKE50', 949.00, '银行卡', '2026-06-16 10:00:00', '已完成', '陈十二', '13000000010', '深圳市福田区福华三路卓越世纪中心', '圆通速递', 'YT99900011101', '2026-06-17 09:00:00', '2026-06-19 15:00:00', 0.00);
INSERT INTO public.orders (order_id, order_no, customer_id, order_date, total_amount, discount_amount, coupon_code, actual_amount, pay_type, pay_time, status, customer_name, customer_phone, customer_address, express_company, tracking_no, ship_time, delivery_time, shipping_fee) VALUES (20, 'SO202501200001', 2, '2026-06-17', 15998.00, 1599.80, 'DIAMOND10', 14398.20, '支付宝', '2026-06-17 10:00:00', '已完成', '李四', '13900000002', '上海市浦东新区陆家嘴环路1000号恒生银行大厦', '京东物流', 'JD88899900001', '2026-06-18 09:00:00', '2026-06-20 15:00:00', 0.00);


--
-- Data for Name: products; Type: TABLE DATA; Schema: public; Owner: supersonic_user
--

INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (1, 'iPhone 15 Pro', '手机数码', 'Apple', 8999.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (2, 'MacBook Air M3', '电脑办公', 'Apple', 9499.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (3, 'AirPods Pro 2', '手机数码', 'Apple', 1899.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (4, '华为 Mate 60 Pro', '手机数码', '华为', 6999.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (5, '戴尔 27寸显示器', '电脑办公', 'Dell', 2499.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (6, '索尼 WH-1000XM5', '手机数码', 'Sony', 2299.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (7, '罗技 MX Master 3S', '电脑办公', 'Logitech', 799.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (8, 'Nike Air Max 270', '运动户外', 'Nike', 999.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (9, 'Adidas Ultraboost', '运动户外', 'Adidas', 1099.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (10, 'SK-II 神仙水', '美妆个护', 'SK-II', 1590.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (11, '海蓝之谜面霜', '美妆个护', 'La Mer', 1999.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (12, '联想 ThinkPad X1', '电脑办公', 'Lenovo', 10999.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (13, '小米 14 Pro', '手机数码', '小米', 4999.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (14, '农夫山泉矿泉水', '食品饮料', '农夫山泉', 2.00);
INSERT INTO public.products (product_id, product_name, category, brand, unit_price) VALUES (15, '三只松鼠坚果礼盒', '食品饮料', '三只松鼠', 99.00);


--
-- Data for Name: order_items; Type: TABLE DATA; Schema: public; Owner: supersonic_user
--

INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (1, 1, 1, 1, 8999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (2, 2, 2, 1, 9499.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (3, 2, 3, 1, 1899.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (4, 3, 4, 1, 6999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (5, 4, 8, 1, 999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (6, 4, 14, 1, 2.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (7, 5, 6, 1, 2299.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (8, 5, 8, 1, 999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (9, 6, 7, 1, 799.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (10, 7, 12, 1, 10999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (11, 7, 2, 1, 9499.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (12, 8, 9, 1, 1099.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (13, 9, 10, 1, 1590.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (14, 10, 3, 1, 1899.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (15, 11, 11, 1, 1999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (16, 12, 6, 1, 2299.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (17, 13, 15, 1, 99.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (18, 14, 5, 1, 2499.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (19, 15, 12, 1, 10999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (20, 16, 3, 1, 1899.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (21, 16, 4, 1, 6999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (22, 17, 13, 1, 4999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (23, 18, 2, 1, 9499.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (24, 19, 8, 1, 999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (25, 20, 1, 1, 8999.00);
INSERT INTO public.order_items (item_id, order_id, product_id, quantity, amount) VALUES (26, 20, 4, 1, 6999.00);


--
-- Name: customers_customer_id_seq; Type: SEQUENCE SET; Schema: public; Owner: supersonic_user
--

SELECT pg_catalog.setval('public.customers_customer_id_seq', 1, false);


--
-- Name: order_items_item_id_seq; Type: SEQUENCE SET; Schema: public; Owner: supersonic_user
--

SELECT pg_catalog.setval('public.order_items_item_id_seq', 1, false);


--
-- Name: orders_order_id_seq; Type: SEQUENCE SET; Schema: public; Owner: supersonic_user
--

SELECT pg_catalog.setval('public.orders_order_id_seq', 1, false);


--
-- Name: products_product_id_seq; Type: SEQUENCE SET; Schema: public; Owner: supersonic_user
--

SELECT pg_catalog.setval('public.products_product_id_seq', 1, false);


--
-- PostgreSQL database dump complete
--

\unrestrict bYKCQPtSiazcy5ScYUYzaReI3kirxtLtax9nd8EGrBquzDSKQwVCuYU6bn3vdPb

