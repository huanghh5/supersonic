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

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: customers; Type: TABLE; Schema: public; Owner: supersonic_user
--

CREATE TABLE public.mall_customers (
    customer_id integer NOT NULL,
    customer_name character varying(100) NOT NULL,
    gender character varying(10),
    city character varying(50),
    level character varying(20) DEFAULT '普通'::character varying,
    register_date date NOT NULL
);


ALTER TABLE public.mall_customers OWNER TO supersonic_user;

--
-- Name: mall_customers_customer_id_seq; Type: SEQUENCE; Schema: public; Owner: supersonic_user
--

CREATE SEQUENCE public.mall_customers_customer_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.mall_customers_customer_id_seq OWNER TO supersonic_user;

--
-- Name: mall_customers_customer_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: supersonic_user
--

ALTER SEQUENCE public.mall_customers_customer_id_seq OWNED BY public.mall_customers.customer_id;


--
-- Name: order_items; Type: TABLE; Schema: public; Owner: supersonic_user
--

CREATE TABLE public.mall_order_items (
    item_id integer NOT NULL,
    order_id integer NOT NULL,
    product_id integer NOT NULL,
    quantity integer NOT NULL,
    amount numeric(12,2) NOT NULL
);


ALTER TABLE public.mall_order_items OWNER TO supersonic_user;

--
-- Name: mall_order_items_item_id_seq; Type: SEQUENCE; Schema: public; Owner: supersonic_user
--

CREATE SEQUENCE public.mall_order_items_item_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.mall_order_items_item_id_seq OWNER TO supersonic_user;

--
-- Name: mall_order_items_item_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: supersonic_user
--

ALTER SEQUENCE public.mall_order_items_item_id_seq OWNED BY public.mall_order_items.item_id;


--
-- Name: orders; Type: TABLE; Schema: public; Owner: supersonic_user
--

CREATE TABLE public.mall_orders (
    order_id integer NOT NULL,
    order_no character varying(20) NOT NULL,
    customer_id integer NOT NULL,
    order_date date NOT NULL,
    total_amount numeric(12,2) NOT NULL,
    discount_amount numeric(12,2) DEFAULT 0,
    coupon_code character varying(50),
    actual_amount numeric(12,2) NOT NULL,
    pay_type character varying(20),
    pay_time timestamp without time zone,
    status character varying(20) DEFAULT '已完成'::character varying,
    customer_name character varying(100),
    customer_phone character varying(20),
    customer_address character varying(300),
    express_company character varying(50),
    tracking_no character varying(50),
    ship_time timestamp without time zone,
    delivery_time timestamp without time zone,
    shipping_fee numeric(8,2) DEFAULT 0
);


ALTER TABLE public.mall_orders OWNER TO supersonic_user;

--
-- Name: mall_orders_order_id_seq; Type: SEQUENCE; Schema: public; Owner: supersonic_user
--

CREATE SEQUENCE public.mall_orders_order_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.mall_orders_order_id_seq OWNER TO supersonic_user;

--
-- Name: mall_orders_order_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: supersonic_user
--

ALTER SEQUENCE public.mall_orders_order_id_seq OWNED BY public.mall_orders.order_id;


--
-- Name: products; Type: TABLE; Schema: public; Owner: supersonic_user
--

CREATE TABLE public.mall_products (
    product_id integer NOT NULL,
    product_name character varying(200) NOT NULL,
    category character varying(50) NOT NULL,
    brand character varying(100),
    unit_price numeric(10,2) NOT NULL
);


ALTER TABLE public.mall_products OWNER TO supersonic_user;

--
-- Name: mall_products_product_id_seq; Type: SEQUENCE; Schema: public; Owner: supersonic_user
--

CREATE SEQUENCE public.mall_products_product_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.mall_products_product_id_seq OWNER TO supersonic_user;

--
-- Name: mall_products_product_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: supersonic_user
--

ALTER SEQUENCE public.mall_products_product_id_seq OWNED BY public.mall_products.product_id;


--
-- Name: customers customer_id; Type: DEFAULT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_customers ALTER COLUMN customer_id SET DEFAULT nextval('public.mall_customers_customer_id_seq'::regclass);


--
-- Name: order_items item_id; Type: DEFAULT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_order_items ALTER COLUMN item_id SET DEFAULT nextval('public.mall_order_items_item_id_seq'::regclass);


--
-- Name: orders order_id; Type: DEFAULT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_orders ALTER COLUMN order_id SET DEFAULT nextval('public.mall_orders_order_id_seq'::regclass);


--
-- Name: products product_id; Type: DEFAULT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_products ALTER COLUMN product_id SET DEFAULT nextval('public.mall_products_product_id_seq'::regclass);


--
-- Name: customers mall_customers_pkey; Type: CONSTRAINT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_customers
    ADD CONSTRAINT mall_customers_pkey PRIMARY KEY (customer_id);


--
-- Name: order_items mall_order_items_pkey; Type: CONSTRAINT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_order_items
    ADD CONSTRAINT mall_order_items_pkey PRIMARY KEY (item_id);


--
-- Name: orders mall_orders_order_no_key; Type: CONSTRAINT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_orders
    ADD CONSTRAINT mall_orders_order_no_key UNIQUE (order_no);


--
-- Name: orders mall_orders_pkey; Type: CONSTRAINT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_orders
    ADD CONSTRAINT mall_orders_pkey PRIMARY KEY (order_id);


--
-- Name: products mall_products_pkey; Type: CONSTRAINT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_products
    ADD CONSTRAINT mall_products_pkey PRIMARY KEY (product_id);


--
-- Name: order_items mall_order_items_order_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_order_items
    ADD CONSTRAINT mall_order_items_order_id_fkey FOREIGN KEY (order_id) REFERENCES public.mall_orders(order_id);


--
-- Name: order_items mall_order_items_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_order_items
    ADD CONSTRAINT mall_order_items_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.mall_products(product_id);


--
-- Name: orders mall_orders_customer_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: supersonic_user
--

ALTER TABLE ONLY public.mall_orders
    ADD CONSTRAINT mall_orders_customer_id_fkey FOREIGN KEY (customer_id) REFERENCES public.mall_customers(customer_id);


--
-- PostgreSQL database dump complete
--


