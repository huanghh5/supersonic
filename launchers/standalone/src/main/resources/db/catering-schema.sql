-- ============================================================
-- Catering demo schema for PostgreSQL
-- Purpose: 创建餐饮演示数据集的4张表
-- ============================================================

-- 餐桌信息表
CREATE TABLE IF NOT EXISTS catering_tables (
    table_id SERIAL PRIMARY KEY,
    table_no VARCHAR(10) NOT NULL,
    area VARCHAR(20) NOT NULL,
    capacity INTEGER NOT NULL,
    status VARCHAR(20) DEFAULT '空闲'
);

-- 菜品信息表
CREATE TABLE IF NOT EXISTS catering_dishes (
    dish_id SERIAL PRIMARY KEY,
    dish_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    sub_category VARCHAR(50),
    price NUMERIC(10,2) NOT NULL,
    cost NUMERIC(10,2),
    is_spicy BOOLEAN DEFAULT FALSE,
    is_signature BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT '在售'
);

-- 餐饮订单主表
CREATE TABLE IF NOT EXISTS catering_orders (
    order_id SERIAL PRIMARY KEY,
    order_no VARCHAR(20) NOT NULL UNIQUE,
    table_id INTEGER,
    order_time TIMESTAMP NOT NULL,
    order_type VARCHAR(10) NOT NULL,
    customer_count INTEGER DEFAULT 1,
    total_amount NUMERIC(12,2) NOT NULL,
    discount_amount NUMERIC(12,2) DEFAULT 0,
    actual_amount NUMERIC(12,2) NOT NULL,
    pay_type VARCHAR(20),
    pay_time TIMESTAMP,
    status VARCHAR(20) DEFAULT '已完成',
    waiter_name VARCHAR(50),
    remark VARCHAR(500),
    FOREIGN KEY (table_id) REFERENCES catering_tables(table_id)
);

-- 餐饮订单明细表
CREATE TABLE IF NOT EXISTS catering_order_items (
    item_id SERIAL PRIMARY KEY,
    order_id INTEGER NOT NULL,
    dish_id INTEGER NOT NULL,
    quantity INTEGER NOT NULL,
    unit_price NUMERIC(10,2) NOT NULL,
    amount NUMERIC(12,2) NOT NULL,
    remark VARCHAR(200),
    FOREIGN KEY (order_id) REFERENCES catering_orders(order_id),
    FOREIGN KEY (dish_id) REFERENCES catering_dishes(dish_id)
);
