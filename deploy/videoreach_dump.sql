--
-- PostgreSQL database dump
--

\restrict loglL0dznru0zRRSNtcGqGXYhGxex5UafmoB7ljNijTnLN1lfdCgh9LtRbYGHBw

-- Dumped from database version 16.14 (Debian 16.14-1.pgdg12+1)
-- Dumped by pg_dump version 16.14 (Debian 16.14-1.pgdg12+1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

ALTER TABLE IF EXISTS ONLY public.viral_video_case DROP CONSTRAINT IF EXISTS viral_video_case_industry_code_fkey;
ALTER TABLE IF EXISTS ONLY public.vd_video_project DROP CONSTRAINT IF EXISTS vd_video_project_script_id_fkey;
ALTER TABLE IF EXISTS ONLY public.vd_render_task DROP CONSTRAINT IF EXISTS vd_render_task_project_id_fkey;
ALTER TABLE IF EXISTS ONLY public.sys_user DROP CONSTRAINT IF EXISTS sys_user_tenant_id_fkey;
ALTER TABLE IF EXISTS ONLY public.store DROP CONSTRAINT IF EXISTS store_merchant_id_fkey;
ALTER TABLE IF EXISTS ONLY public.pb_publish_task DROP CONSTRAINT IF EXISTS pb_publish_task_render_task_id_fkey;
ALTER TABLE IF EXISTS ONLY public.merchant DROP CONSTRAINT IF EXISTS merchant_tenant_id_fkey;
ALTER TABLE IF EXISTS ONLY public.marketing_speech_hook DROP CONSTRAINT IF EXISTS marketing_speech_hook_industry_code_fkey;
ALTER TABLE IF EXISTS ONLY public.knowledge_document DROP CONSTRAINT IF EXISTS knowledge_document_industry_code_fkey;
ALTER TABLE IF EXISTS ONLY public.knowledge_chunk DROP CONSTRAINT IF EXISTS knowledge_chunk_doc_id_fkey;
ALTER TABLE IF EXISTS ONLY public.ct_script DROP CONSTRAINT IF EXISTS ct_script_topic_id_fkey;
ALTER TABLE IF EXISTS ONLY public.ct_script_scene DROP CONSTRAINT IF EXISTS ct_script_scene_script_id_fkey;
ALTER TABLE IF EXISTS ONLY public.brand DROP CONSTRAINT IF EXISTS brand_tenant_id_fkey;
ALTER TABLE IF EXISTS ONLY public.brand DROP CONSTRAINT IF EXISTS brand_merchant_id_fkey;
ALTER TABLE IF EXISTS ONLY public.ai_context_source DROP CONSTRAINT IF EXISTS ai_context_source_merchant_id_fkey;
DROP INDEX IF EXISTS public.uk_store_service_unique;
DROP INDEX IF EXISTS public.uk_store_product_unique;
DROP INDEX IF EXISTS public.uk_service_tenant_code;
DROP INDEX IF EXISTS public.uk_product_tenant_code;
DROP INDEX IF EXISTS public.uk_campaign_tenant_code;
DROP INDEX IF EXISTS public.idx_speech_scene;
DROP INDEX IF EXISTS public.idx_speech_industry;
DROP INDEX IF EXISTS public.idx_service_merchant_brand;
DROP INDEX IF EXISTS public.idx_product_merchant_brand;
DROP INDEX IF EXISTS public.idx_mch_audit_log;
DROP INDEX IF EXISTS public.idx_kdoc_tenant_mch;
DROP INDEX IF EXISTS public.idx_kdoc_industry;
DROP INDEX IF EXISTS public.idx_ind_code;
DROP INDEX IF EXISTS public.idx_chunk_tenant;
DROP INDEX IF EXISTS public.idx_chunk_industry;
DROP INDEX IF EXISTS public.idx_chunk_embedding;
DROP INDEX IF EXISTS public.idx_chunk_doc;
DROP INDEX IF EXISTS public.idx_case_industry;
DROP INDEX IF EXISTS public.idx_campaign_time_guard;
DROP INDEX IF EXISTS public.idx_brand_tenant;
DROP INDEX IF EXISTS public.idx_audience_tenant_merchant;
DROP INDEX IF EXISTS public.idx_ai_ctx_type;
DROP INDEX IF EXISTS public.idx_ai_ctx_tenant_mch;
DROP INDEX IF EXISTS public.idx_ai_ctx_fact_level;
ALTER TABLE IF EXISTS ONLY public.viral_video_case DROP CONSTRAINT IF EXISTS viral_video_case_pkey;
ALTER TABLE IF EXISTS ONLY public.vd_video_project DROP CONSTRAINT IF EXISTS vd_video_project_pkey;
ALTER TABLE IF EXISTS ONLY public.vd_render_task DROP CONSTRAINT IF EXISTS vd_render_task_pkey;
ALTER TABLE IF EXISTS ONLY public.sys_user DROP CONSTRAINT IF EXISTS sys_user_pkey;
ALTER TABLE IF EXISTS ONLY public.sys_tenant DROP CONSTRAINT IF EXISTS sys_tenant_pkey;
ALTER TABLE IF EXISTS ONLY public.store_service DROP CONSTRAINT IF EXISTS store_service_pkey;
ALTER TABLE IF EXISTS ONLY public.store_product DROP CONSTRAINT IF EXISTS store_product_pkey;
ALTER TABLE IF EXISTS ONLY public.store DROP CONSTRAINT IF EXISTS store_pkey;
ALTER TABLE IF EXISTS ONLY public.service DROP CONSTRAINT IF EXISTS service_pkey;
ALTER TABLE IF EXISTS ONLY public.product DROP CONSTRAINT IF EXISTS product_pkey;
ALTER TABLE IF EXISTS ONLY public.pb_publish_task DROP CONSTRAINT IF EXISTS pb_publish_task_pkey;
ALTER TABLE IF EXISTS ONLY public.pb_platform_account DROP CONSTRAINT IF EXISTS pb_platform_account_pkey;
ALTER TABLE IF EXISTS ONLY public.merchant DROP CONSTRAINT IF EXISTS merchant_pkey;
ALTER TABLE IF EXISTS ONLY public.merchant_audit_log DROP CONSTRAINT IF EXISTS merchant_audit_log_pkey;
ALTER TABLE IF EXISTS ONLY public.md_media_asset DROP CONSTRAINT IF EXISTS md_media_asset_pkey;
ALTER TABLE IF EXISTS ONLY public.marketing_speech_hook DROP CONSTRAINT IF EXISTS marketing_speech_hook_pkey;
ALTER TABLE IF EXISTS ONLY public.knowledge_industry DROP CONSTRAINT IF EXISTS knowledge_industry_pkey;
ALTER TABLE IF EXISTS ONLY public.knowledge_industry DROP CONSTRAINT IF EXISTS knowledge_industry_industry_code_key;
ALTER TABLE IF EXISTS ONLY public.knowledge_document DROP CONSTRAINT IF EXISTS knowledge_document_pkey;
ALTER TABLE IF EXISTS ONLY public.knowledge_chunk DROP CONSTRAINT IF EXISTS knowledge_chunk_pkey;
ALTER TABLE IF EXISTS ONLY public.knowledge_base DROP CONSTRAINT IF EXISTS knowledge_base_pkey;
ALTER TABLE IF EXISTS ONLY public.ct_topic DROP CONSTRAINT IF EXISTS ct_topic_pkey;
ALTER TABLE IF EXISTS ONLY public.ct_script_scene DROP CONSTRAINT IF EXISTS ct_script_scene_pkey;
ALTER TABLE IF EXISTS ONLY public.ct_script DROP CONSTRAINT IF EXISTS ct_script_pkey;
ALTER TABLE IF EXISTS ONLY public.crm_customer_lead DROP CONSTRAINT IF EXISTS crm_customer_lead_pkey;
ALTER TABLE IF EXISTS ONLY public.campaign DROP CONSTRAINT IF EXISTS campaign_pkey;
ALTER TABLE IF EXISTS ONLY public.brand DROP CONSTRAINT IF EXISTS brand_pkey;
ALTER TABLE IF EXISTS ONLY public.brand DROP CONSTRAINT IF EXISTS brand_brand_code_key;
ALTER TABLE IF EXISTS ONLY public.billing_subscription DROP CONSTRAINT IF EXISTS billing_subscription_tenant_id_key;
ALTER TABLE IF EXISTS ONLY public.billing_subscription DROP CONSTRAINT IF EXISTS billing_subscription_pkey;
ALTER TABLE IF EXISTS ONLY public.audience_profile DROP CONSTRAINT IF EXISTS audience_profile_pkey;
ALTER TABLE IF EXISTS ONLY public.ai_context_source DROP CONSTRAINT IF EXISTS ai_context_source_pkey;
ALTER TABLE IF EXISTS public.viral_video_case ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.sys_user ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.store_service ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.store_product ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.store ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.service ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.product ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.pb_publish_task ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.pb_platform_account ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.merchant_audit_log ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.merchant ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.marketing_speech_hook ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.knowledge_industry ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.knowledge_document ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.knowledge_chunk ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.knowledge_base ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.ct_topic ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.ct_script_scene ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.ct_script ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.crm_customer_lead ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.campaign ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.brand ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.billing_subscription ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.audience_profile ALTER COLUMN id DROP DEFAULT;
ALTER TABLE IF EXISTS public.ai_context_source ALTER COLUMN id DROP DEFAULT;
DROP SEQUENCE IF EXISTS public.viral_video_case_id_seq;
DROP TABLE IF EXISTS public.viral_video_case;
DROP TABLE IF EXISTS public.vd_video_project;
DROP TABLE IF EXISTS public.vd_render_task;
DROP SEQUENCE IF EXISTS public.sys_user_id_seq;
DROP TABLE IF EXISTS public.sys_user;
DROP TABLE IF EXISTS public.sys_tenant;
DROP SEQUENCE IF EXISTS public.store_service_id_seq;
DROP TABLE IF EXISTS public.store_service;
DROP SEQUENCE IF EXISTS public.store_product_id_seq;
DROP TABLE IF EXISTS public.store_product;
DROP SEQUENCE IF EXISTS public.store_id_seq;
DROP TABLE IF EXISTS public.store;
DROP SEQUENCE IF EXISTS public.service_id_seq;
DROP TABLE IF EXISTS public.service;
DROP SEQUENCE IF EXISTS public.product_id_seq;
DROP TABLE IF EXISTS public.product;
DROP SEQUENCE IF EXISTS public.pb_publish_task_id_seq;
DROP TABLE IF EXISTS public.pb_publish_task;
DROP SEQUENCE IF EXISTS public.pb_platform_account_id_seq;
DROP TABLE IF EXISTS public.pb_platform_account;
DROP SEQUENCE IF EXISTS public.merchant_id_seq;
DROP SEQUENCE IF EXISTS public.merchant_audit_log_id_seq;
DROP TABLE IF EXISTS public.merchant_audit_log;
DROP TABLE IF EXISTS public.merchant;
DROP TABLE IF EXISTS public.md_media_asset;
DROP SEQUENCE IF EXISTS public.marketing_speech_hook_id_seq;
DROP TABLE IF EXISTS public.marketing_speech_hook;
DROP SEQUENCE IF EXISTS public.knowledge_industry_id_seq;
DROP TABLE IF EXISTS public.knowledge_industry;
DROP SEQUENCE IF EXISTS public.knowledge_document_id_seq;
DROP TABLE IF EXISTS public.knowledge_document;
DROP SEQUENCE IF EXISTS public.knowledge_chunk_id_seq;
DROP TABLE IF EXISTS public.knowledge_chunk;
DROP SEQUENCE IF EXISTS public.knowledge_base_id_seq;
DROP TABLE IF EXISTS public.knowledge_base;
DROP SEQUENCE IF EXISTS public.ct_topic_id_seq;
DROP TABLE IF EXISTS public.ct_topic;
DROP SEQUENCE IF EXISTS public.ct_script_scene_id_seq;
DROP TABLE IF EXISTS public.ct_script_scene;
DROP SEQUENCE IF EXISTS public.ct_script_id_seq;
DROP TABLE IF EXISTS public.ct_script;
DROP SEQUENCE IF EXISTS public.crm_customer_lead_id_seq;
DROP TABLE IF EXISTS public.crm_customer_lead;
DROP SEQUENCE IF EXISTS public.campaign_id_seq;
DROP TABLE IF EXISTS public.campaign;
DROP SEQUENCE IF EXISTS public.brand_id_seq;
DROP TABLE IF EXISTS public.brand;
DROP SEQUENCE IF EXISTS public.billing_subscription_id_seq;
DROP TABLE IF EXISTS public.billing_subscription;
DROP SEQUENCE IF EXISTS public.audience_profile_id_seq;
DROP TABLE IF EXISTS public.audience_profile;
DROP SEQUENCE IF EXISTS public.ai_context_source_id_seq;
DROP TABLE IF EXISTS public.ai_context_source;
DROP EXTENSION IF EXISTS vector;
--
-- Name: vector; Type: EXTENSION; Schema: -; Owner: -
--

CREATE EXTENSION IF NOT EXISTS vector WITH SCHEMA public;


--
-- Name: EXTENSION vector; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION vector IS 'vector data type and ivfflat and hnsw access methods';


SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: ai_context_source; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.ai_context_source (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    merchant_id bigint NOT NULL,
    source_type character varying(64) NOT NULL,
    source_id character varying(64) NOT NULL,
    title character varying(255) NOT NULL,
    fact_level character varying(16) DEFAULT 'GRADE_A'::character varying NOT NULL,
    content_text text NOT NULL,
    content_json jsonb,
    version integer DEFAULT 1 NOT NULL,
    valid_until timestamp with time zone,
    is_active boolean DEFAULT true NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.ai_context_source OWNER TO postgres;

--
-- Name: ai_context_source_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.ai_context_source_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.ai_context_source_id_seq OWNER TO postgres;

--
-- Name: ai_context_source_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.ai_context_source_id_seq OWNED BY public.ai_context_source.id;


--
-- Name: audience_profile; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.audience_profile (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    merchant_id bigint NOT NULL,
    brand_id bigint,
    name character varying(128) NOT NULL,
    demographics character varying(256),
    pain_points text,
    buying_motivation text,
    hesitations text,
    suggested_cta text,
    status character varying(32) DEFAULT 'ACTIVE'::character varying NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.audience_profile OWNER TO postgres;

--
-- Name: audience_profile_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.audience_profile_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.audience_profile_id_seq OWNER TO postgres;

--
-- Name: audience_profile_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.audience_profile_id_seq OWNED BY public.audience_profile.id;


--
-- Name: billing_subscription; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.billing_subscription (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    plan_name character varying(64) NOT NULL,
    compute_credits_total integer DEFAULT 1000,
    compute_credits_used integer DEFAULT 0,
    expires_at timestamp with time zone,
    status character varying(32) DEFAULT 'ACTIVE'::character varying
);


ALTER TABLE public.billing_subscription OWNER TO postgres;

--
-- Name: billing_subscription_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.billing_subscription_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.billing_subscription_id_seq OWNER TO postgres;

--
-- Name: billing_subscription_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.billing_subscription_id_seq OWNED BY public.billing_subscription.id;


--
-- Name: brand; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.brand (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    merchant_id bigint NOT NULL,
    brand_code character varying(64) NOT NULL,
    name character varying(128) NOT NULL,
    slogan character varying(255),
    positioning character varying(255),
    brand_story text,
    tone_voice character varying(64) DEFAULT 'PROFESSIONAL'::character varying,
    primary_color character varying(32) DEFAULT '#7C3AED'::character varying,
    secondary_color character varying(32) DEFAULT '#4F46E5'::character varying,
    logo_light_url character varying(512),
    logo_dark_url character varying(512),
    watermark_rule character varying(128) DEFAULT 'TOP_RIGHT'::character varying,
    recommended_words text DEFAULT '[]'::text,
    forbidden_words text DEFAULT '[]'::text,
    status character varying(32) DEFAULT 'ACTIVE'::character varying,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    is_deleted integer DEFAULT 0
);


ALTER TABLE public.brand OWNER TO postgres;

--
-- Name: brand_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.brand_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.brand_id_seq OWNER TO postgres;

--
-- Name: brand_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.brand_id_seq OWNED BY public.brand.id;


--
-- Name: campaign; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.campaign (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    merchant_id bigint NOT NULL,
    brand_id bigint,
    store_id bigint,
    campaign_code character varying(64) NOT NULL,
    title character varying(128) NOT NULL,
    campaign_type character varying(64) DEFAULT 'DISCOUNT'::character varying NOT NULL,
    offer_details text,
    banner_url character varying(512),
    start_at timestamp with time zone NOT NULL,
    end_at timestamp with time zone NOT NULL,
    quota_limit integer DEFAULT 100,
    quota_remaining integer DEFAULT 100,
    status character varying(32) DEFAULT 'ACTIVE'::character varying NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.campaign OWNER TO postgres;

--
-- Name: campaign_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.campaign_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.campaign_id_seq OWNER TO postgres;

--
-- Name: campaign_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.campaign_id_seq OWNED BY public.campaign.id;


--
-- Name: crm_customer_lead; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.crm_customer_lead (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    customer_name character varying(64),
    phone character varying(32),
    channel character varying(32),
    intention character varying(32) DEFAULT 'MEDIUM'::character varying,
    consult_content text,
    status character varying(32) DEFAULT 'PENDING'::character varying,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.crm_customer_lead OWNER TO postgres;

--
-- Name: crm_customer_lead_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.crm_customer_lead_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.crm_customer_lead_id_seq OWNER TO postgres;

--
-- Name: crm_customer_lead_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.crm_customer_lead_id_seq OWNED BY public.crm_customer_lead.id;


--
-- Name: ct_script; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.ct_script (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    topic_id bigint,
    title character varying(255) NOT NULL,
    duration integer DEFAULT 30,
    cta text,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.ct_script OWNER TO postgres;

--
-- Name: ct_script_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.ct_script_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.ct_script_id_seq OWNER TO postgres;

--
-- Name: ct_script_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.ct_script_id_seq OWNED BY public.ct_script.id;


--
-- Name: ct_script_scene; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.ct_script_scene (
    id bigint NOT NULL,
    script_id bigint NOT NULL,
    scene_index integer NOT NULL,
    duration integer NOT NULL,
    shot character varying(128),
    visual text,
    voiceover text,
    subtitle text
);


ALTER TABLE public.ct_script_scene OWNER TO postgres;

--
-- Name: ct_script_scene_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.ct_script_scene_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.ct_script_scene_id_seq OWNER TO postgres;

--
-- Name: ct_script_scene_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.ct_script_scene_id_seq OWNED BY public.ct_script_scene.id;


--
-- Name: ct_topic; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.ct_topic (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    title character varying(255) NOT NULL,
    industry character varying(64) NOT NULL,
    target_audience character varying(128),
    hook text,
    score integer DEFAULT 85,
    status character varying(32) DEFAULT 'APPROVED'::character varying,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.ct_topic OWNER TO postgres;

--
-- Name: ct_topic_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.ct_topic_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.ct_topic_id_seq OWNER TO postgres;

--
-- Name: ct_topic_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.ct_topic_id_seq OWNED BY public.ct_topic.id;


--
-- Name: knowledge_base; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.knowledge_base (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    name character varying(128) NOT NULL,
    industry character varying(64) NOT NULL,
    description text,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.knowledge_base OWNER TO postgres;

--
-- Name: knowledge_base_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.knowledge_base_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.knowledge_base_id_seq OWNER TO postgres;

--
-- Name: knowledge_base_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.knowledge_base_id_seq OWNED BY public.knowledge_base.id;


--
-- Name: knowledge_chunk; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.knowledge_chunk (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    doc_id bigint NOT NULL,
    industry_code character varying(64) NOT NULL,
    chunk_index integer NOT NULL,
    chunk_content text NOT NULL,
    token_count integer DEFAULT 0 NOT NULL,
    embedding public.vector(768),
    metadata jsonb DEFAULT '{}'::jsonb,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.knowledge_chunk OWNER TO postgres;

--
-- Name: knowledge_chunk_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.knowledge_chunk_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.knowledge_chunk_id_seq OWNER TO postgres;

--
-- Name: knowledge_chunk_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.knowledge_chunk_id_seq OWNED BY public.knowledge_chunk.id;


--
-- Name: knowledge_document; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.knowledge_document (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    merchant_id bigint,
    industry_code character varying(64) NOT NULL,
    doc_code character varying(64) NOT NULL,
    title character varying(255) NOT NULL,
    category character varying(64) NOT NULL,
    content text NOT NULL,
    chunk_count integer DEFAULT 0 NOT NULL,
    status character varying(32) DEFAULT 'INDEXED'::character varying NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.knowledge_document OWNER TO postgres;

--
-- Name: knowledge_document_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.knowledge_document_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.knowledge_document_id_seq OWNER TO postgres;

--
-- Name: knowledge_document_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.knowledge_document_id_seq OWNED BY public.knowledge_document.id;


--
-- Name: knowledge_industry; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.knowledge_industry (
    id bigint NOT NULL,
    industry_code character varying(64) NOT NULL,
    industry_name character varying(128) NOT NULL,
    icon_name character varying(64) DEFAULT 'Store'::character varying,
    marketing_logic text NOT NULL,
    recommended_hooks jsonb DEFAULT '[]'::jsonb,
    trust_elements jsonb DEFAULT '[]'::jsonb,
    is_active boolean DEFAULT true NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.knowledge_industry OWNER TO postgres;

--
-- Name: knowledge_industry_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.knowledge_industry_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.knowledge_industry_id_seq OWNER TO postgres;

--
-- Name: knowledge_industry_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.knowledge_industry_id_seq OWNED BY public.knowledge_industry.id;


--
-- Name: marketing_speech_hook; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.marketing_speech_hook (
    id bigint NOT NULL,
    industry_code character varying(64) NOT NULL,
    scene_type character varying(64) NOT NULL,
    title character varying(128) NOT NULL,
    speech_text text NOT NULL,
    effectiveness_score integer DEFAULT 90 NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.marketing_speech_hook OWNER TO postgres;

--
-- Name: marketing_speech_hook_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.marketing_speech_hook_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.marketing_speech_hook_id_seq OWNER TO postgres;

--
-- Name: marketing_speech_hook_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.marketing_speech_hook_id_seq OWNED BY public.marketing_speech_hook.id;


--
-- Name: md_media_asset; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.md_media_asset (
    id character varying(64) NOT NULL,
    tenant_id character varying(64) NOT NULL,
    file_name character varying(255) NOT NULL,
    file_url character varying(512) NOT NULL,
    file_type character varying(32) NOT NULL,
    file_size bigint,
    duration integer,
    tags jsonb,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.md_media_asset OWNER TO postgres;

--
-- Name: merchant; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.merchant (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    brand_name character varying(128) NOT NULL,
    industry_category character varying(64) NOT NULL,
    logo_url character varying(512),
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    merchant_code character varying(64),
    name character varying(128),
    display_name character varying(128),
    industry_sub_category character varying(64),
    country_code character varying(8) DEFAULT 'CN'::character varying,
    city character varying(64),
    address character varying(255),
    default_timezone character varying(64) DEFAULT 'Asia/Shanghai'::character varying,
    default_currency character varying(8) DEFAULT 'CNY'::character varying,
    default_locale character varying(16) DEFAULT 'zh-CN'::character varying,
    contact_name character varying(64),
    contact_phone character varying(32),
    contact_email character varying(128),
    description text,
    business_license_no character varying(64),
    status character varying(32) DEFAULT 'ACTIVE'::character varying,
    completeness_score integer DEFAULT 0,
    missing_items text DEFAULT '[]'::text,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    is_deleted integer DEFAULT 0
);


ALTER TABLE public.merchant OWNER TO postgres;

--
-- Name: merchant_audit_log; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.merchant_audit_log (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    merchant_id bigint NOT NULL,
    action character varying(64) NOT NULL,
    field_name character varying(64),
    old_value text,
    new_value text,
    operator_id character varying(64),
    operator_name character varying(64),
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.merchant_audit_log OWNER TO postgres;

--
-- Name: merchant_audit_log_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.merchant_audit_log_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.merchant_audit_log_id_seq OWNER TO postgres;

--
-- Name: merchant_audit_log_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.merchant_audit_log_id_seq OWNED BY public.merchant_audit_log.id;


--
-- Name: merchant_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.merchant_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.merchant_id_seq OWNER TO postgres;

--
-- Name: merchant_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.merchant_id_seq OWNED BY public.merchant.id;


--
-- Name: pb_platform_account; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.pb_platform_account (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    platform character varying(32) NOT NULL,
    account_name character varying(128) NOT NULL,
    account_uid character varying(128),
    access_token_encrypted text,
    status character varying(32) DEFAULT 'ACTIVE'::character varying
);


ALTER TABLE public.pb_platform_account OWNER TO postgres;

--
-- Name: pb_platform_account_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.pb_platform_account_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.pb_platform_account_id_seq OWNER TO postgres;

--
-- Name: pb_platform_account_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.pb_platform_account_id_seq OWNED BY public.pb_platform_account.id;


--
-- Name: pb_publish_task; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.pb_publish_task (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    render_task_id character varying(64),
    platform character varying(32) NOT NULL,
    scheduled_at timestamp with time zone,
    status character varying(32) DEFAULT 'PENDING'::character varying,
    publish_url character varying(512),
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.pb_publish_task OWNER TO postgres;

--
-- Name: pb_publish_task_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.pb_publish_task_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.pb_publish_task_id_seq OWNER TO postgres;

--
-- Name: pb_publish_task_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.pb_publish_task_id_seq OWNED BY public.pb_publish_task.id;


--
-- Name: product; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.product (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    merchant_id bigint NOT NULL,
    brand_id bigint,
    product_code character varying(64) NOT NULL,
    name character varying(128) NOT NULL,
    category character varying(64) DEFAULT '经典招牌'::character varying,
    description text,
    selling_points text,
    standard_price numeric(10,2) DEFAULT 0.00 NOT NULL,
    unit character varying(32) DEFAULT '份'::character varying,
    image_url character varying(512),
    status character varying(32) DEFAULT 'ACTIVE'::character varying NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.product OWNER TO postgres;

--
-- Name: product_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.product_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.product_id_seq OWNER TO postgres;

--
-- Name: product_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.product_id_seq OWNED BY public.product.id;


--
-- Name: service; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.service (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    merchant_id bigint NOT NULL,
    brand_id bigint,
    service_code character varying(64) NOT NULL,
    name character varying(128) NOT NULL,
    category character varying(64) DEFAULT '体验课/服务'::character varying,
    duration integer DEFAULT 60,
    description text,
    selling_points text,
    standard_price numeric(10,2) DEFAULT 0.00 NOT NULL,
    booking_notice text,
    image_url character varying(512),
    status character varying(32) DEFAULT 'ACTIVE'::character varying NOT NULL,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.service OWNER TO postgres;

--
-- Name: service_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.service_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.service_id_seq OWNER TO postgres;

--
-- Name: service_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.service_id_seq OWNED BY public.service.id;


--
-- Name: store; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.store (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    merchant_id bigint NOT NULL,
    store_name character varying(128) NOT NULL,
    city character varying(64),
    address character varying(255),
    contact_phone character varying(32),
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    brand_id bigint,
    store_code character varying(64),
    store_type character varying(32) DEFAULT 'DIRECT'::character varying,
    country_code character varying(8) DEFAULT 'CN'::character varying,
    district character varying(64),
    longitude numeric(10,6),
    latitude numeric(10,6),
    timezone character varying(64) DEFAULT 'Asia/Shanghai'::character varying,
    contact_manager character varying(64),
    business_hours text DEFAULT '{"openTime":"10:00","closeTime":"22:00","days":["1","2","3","4","5","6","7"]}'::text,
    special_hours_note character varying(255),
    status character varying(32) DEFAULT 'OPENING'::character varying,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    is_deleted integer DEFAULT 0
);


ALTER TABLE public.store OWNER TO postgres;

--
-- Name: store_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.store_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.store_id_seq OWNER TO postgres;

--
-- Name: store_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.store_id_seq OWNED BY public.store.id;


--
-- Name: store_product; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.store_product (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    store_id bigint NOT NULL,
    product_id bigint NOT NULL,
    price numeric(10,2) NOT NULL,
    original_price numeric(10,2),
    stock_status character varying(32) DEFAULT 'IN_STOCK'::character varying,
    status character varying(32) DEFAULT 'ON_SALE'::character varying NOT NULL,
    valid_from timestamp with time zone,
    valid_to timestamp with time zone,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.store_product OWNER TO postgres;

--
-- Name: store_product_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.store_product_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.store_product_id_seq OWNER TO postgres;

--
-- Name: store_product_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.store_product_id_seq OWNED BY public.store_product.id;


--
-- Name: store_service; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.store_service (
    id bigint NOT NULL,
    tenant_id character varying(64) DEFAULT 'tenant_default'::character varying NOT NULL,
    store_id bigint NOT NULL,
    service_id bigint NOT NULL,
    price numeric(10,2) NOT NULL,
    original_price numeric(10,2),
    booking_rule text,
    status character varying(32) DEFAULT 'ON_SALE'::character varying NOT NULL,
    valid_from timestamp with time zone,
    valid_to timestamp with time zone,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP NOT NULL
);


ALTER TABLE public.store_service OWNER TO postgres;

--
-- Name: store_service_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.store_service_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.store_service_id_seq OWNER TO postgres;

--
-- Name: store_service_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.store_service_id_seq OWNED BY public.store_service.id;


--
-- Name: sys_tenant; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.sys_tenant (
    id character varying(64) NOT NULL,
    name character varying(128) NOT NULL,
    plan_tier character varying(32) DEFAULT 'TRIAL'::character varying,
    status character varying(32) DEFAULT 'ACTIVE'::character varying,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.sys_tenant OWNER TO postgres;

--
-- Name: sys_user; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.sys_user (
    id bigint NOT NULL,
    tenant_id character varying(64) NOT NULL,
    username character varying(64) NOT NULL,
    phone character varying(32) NOT NULL,
    password_hash character varying(255),
    role character varying(32) DEFAULT 'MERCHANT_ADMIN'::character varying,
    status character varying(32) DEFAULT 'ACTIVE'::character varying,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.sys_user OWNER TO postgres;

--
-- Name: sys_user_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.sys_user_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.sys_user_id_seq OWNER TO postgres;

--
-- Name: sys_user_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.sys_user_id_seq OWNED BY public.sys_user.id;


--
-- Name: vd_render_task; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.vd_render_task (
    id character varying(64) NOT NULL,
    tenant_id character varying(64) NOT NULL,
    project_id character varying(64) NOT NULL,
    output_url character varying(512),
    progress integer DEFAULT 0,
    status character varying(32) DEFAULT 'QUEUED'::character varying,
    error_message text,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.vd_render_task OWNER TO postgres;

--
-- Name: vd_video_project; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.vd_video_project (
    id character varying(64) NOT NULL,
    tenant_id character varying(64) NOT NULL,
    script_id bigint,
    title character varying(255) NOT NULL,
    aspect_ratio character varying(16) DEFAULT '9:16'::character varying,
    status character varying(32) DEFAULT 'EDITING'::character varying,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.vd_video_project OWNER TO postgres;

--
-- Name: viral_video_case; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.viral_video_case (
    id bigint NOT NULL,
    industry_code character varying(64) NOT NULL,
    case_code character varying(64) NOT NULL,
    title character varying(255) NOT NULL,
    platform character varying(64) NOT NULL,
    video_type character varying(64) NOT NULL,
    views_count character varying(64) NOT NULL,
    conversion_rate character varying(64) NOT NULL,
    hook_script text NOT NULL,
    body_script text NOT NULL,
    cta_script text NOT NULL,
    key_takeaways text NOT NULL,
    tags jsonb DEFAULT '[]'::jsonb,
    created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.viral_video_case OWNER TO postgres;

--
-- Name: viral_video_case_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.viral_video_case_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.viral_video_case_id_seq OWNER TO postgres;

--
-- Name: viral_video_case_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.viral_video_case_id_seq OWNED BY public.viral_video_case.id;


--
-- Name: ai_context_source id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ai_context_source ALTER COLUMN id SET DEFAULT nextval('public.ai_context_source_id_seq'::regclass);


--
-- Name: audience_profile id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.audience_profile ALTER COLUMN id SET DEFAULT nextval('public.audience_profile_id_seq'::regclass);


--
-- Name: billing_subscription id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.billing_subscription ALTER COLUMN id SET DEFAULT nextval('public.billing_subscription_id_seq'::regclass);


--
-- Name: brand id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.brand ALTER COLUMN id SET DEFAULT nextval('public.brand_id_seq'::regclass);


--
-- Name: campaign id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.campaign ALTER COLUMN id SET DEFAULT nextval('public.campaign_id_seq'::regclass);


--
-- Name: crm_customer_lead id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.crm_customer_lead ALTER COLUMN id SET DEFAULT nextval('public.crm_customer_lead_id_seq'::regclass);


--
-- Name: ct_script id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ct_script ALTER COLUMN id SET DEFAULT nextval('public.ct_script_id_seq'::regclass);


--
-- Name: ct_script_scene id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ct_script_scene ALTER COLUMN id SET DEFAULT nextval('public.ct_script_scene_id_seq'::regclass);


--
-- Name: ct_topic id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ct_topic ALTER COLUMN id SET DEFAULT nextval('public.ct_topic_id_seq'::regclass);


--
-- Name: knowledge_base id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_base ALTER COLUMN id SET DEFAULT nextval('public.knowledge_base_id_seq'::regclass);


--
-- Name: knowledge_chunk id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_chunk ALTER COLUMN id SET DEFAULT nextval('public.knowledge_chunk_id_seq'::regclass);


--
-- Name: knowledge_document id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_document ALTER COLUMN id SET DEFAULT nextval('public.knowledge_document_id_seq'::regclass);


--
-- Name: knowledge_industry id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_industry ALTER COLUMN id SET DEFAULT nextval('public.knowledge_industry_id_seq'::regclass);


--
-- Name: marketing_speech_hook id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.marketing_speech_hook ALTER COLUMN id SET DEFAULT nextval('public.marketing_speech_hook_id_seq'::regclass);


--
-- Name: merchant id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.merchant ALTER COLUMN id SET DEFAULT nextval('public.merchant_id_seq'::regclass);


--
-- Name: merchant_audit_log id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.merchant_audit_log ALTER COLUMN id SET DEFAULT nextval('public.merchant_audit_log_id_seq'::regclass);


--
-- Name: pb_platform_account id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pb_platform_account ALTER COLUMN id SET DEFAULT nextval('public.pb_platform_account_id_seq'::regclass);


--
-- Name: pb_publish_task id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pb_publish_task ALTER COLUMN id SET DEFAULT nextval('public.pb_publish_task_id_seq'::regclass);


--
-- Name: product id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product ALTER COLUMN id SET DEFAULT nextval('public.product_id_seq'::regclass);


--
-- Name: service id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.service ALTER COLUMN id SET DEFAULT nextval('public.service_id_seq'::regclass);


--
-- Name: store id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.store ALTER COLUMN id SET DEFAULT nextval('public.store_id_seq'::regclass);


--
-- Name: store_product id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.store_product ALTER COLUMN id SET DEFAULT nextval('public.store_product_id_seq'::regclass);


--
-- Name: store_service id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.store_service ALTER COLUMN id SET DEFAULT nextval('public.store_service_id_seq'::regclass);


--
-- Name: sys_user id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sys_user ALTER COLUMN id SET DEFAULT nextval('public.sys_user_id_seq'::regclass);


--
-- Name: viral_video_case id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.viral_video_case ALTER COLUMN id SET DEFAULT nextval('public.viral_video_case_id_seq'::regclass);


--
-- Data for Name: ai_context_source; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.ai_context_source (id, tenant_id, merchant_id, source_type, source_id, title, fact_level, content_text, content_json, version, valid_until, is_active, created_at, updated_at) FROM stdin;
1	tenant_default	1	MERCHANT_INFO	MCH-001	商家主体与经营资质事实	GRADE_A	【主体资质事实】\n- 经营主体：鹿鸣餐饮管理有限公司\n- 对外招牌：鹿鸣炭火烤肉\n- 行业分类：餐饮美食 / 日韩烤肉 / 炭火肉料理\n- 城市主场：陕西省西安市\n- 品牌简介：主打现切炭火鲜肉与秘制蘸料，传承10年慢火熬制工艺，大众点评同城必吃榜标杆品牌。	{"city": "西安市", "level": "GRADE_A", "industry": "餐饮美食"}	1	\N	t	2026-11-04 10:01:48.989132+00	2026-11-04 10:01:48.989132+00
2	tenant_default	1	BRAND_VOICE	BRD-001	鹿鸣烤肉 · 品牌视觉与声音调性事实	GRADE_A	【品牌调性与视觉规范事实】\n- 品牌名称：鹿鸣炭火烤肉\n- 口播标语（Slogan）：炭火慢烤现切鲜肉，每一口都是治愈烟火气\n- 口吻风格：温暖烟火气、真诚质朴、食指大动的肉食专家\n- 视觉主色：#E11D48 (胭脂红), #EA580C (炭火橙), #D97706 (琥珀金)\n- 视频推荐口播词：["鲜肉现切", "慢火炭烤", "滋滋冒油", "爆汁鲜嫩", "聚餐首选"]\n- 视频严禁违禁词：["全网第一", "绝对顶级", "假一赔万", "永久免费"]	{"tone": "烟火气、热情真诚", "colors": ["#E11D48", "#EA580C", "#D97706"]}	1	\N	t	2026-11-04 10:01:48.989132+00	2026-11-04 10:01:48.989132+00
3	tenant_default	1	STORE_NETWORK	STR-001	高新万达旗舰店 · 物理POI与营业时效事实	GRADE_A	【线下门店与物理POI事实】\n- 门店全称：鹿鸣炭火烤肉 (高新万达旗舰店)\n- 详细地址：陕西省西安市雁塔区唐延路35号高新万达广场4楼402铺位\n- GPS高德经纬度：108.889345, 34.221567 (高德地图已认证商户)\n- 营业时间：周一至周日 11:00 - 22:30 (全天营业，支持错峰夜宵)\n- 咨询预约电话：029-88886666\n- 停车与交通：万达广场地下B2/B3停车场（就餐免费停车2小时）	{"city": "西安市", "district": "雁塔区", "storeCode": "STR-XA-001"}	1	\N	t	2026-11-04 10:01:48.989132+00	2026-11-04 10:01:48.989132+00
4	tenant_default	1	PRODUCT_CATALOG	PRD-001	招牌主打 · 秘制雪花炭烤牛小排事实	GRADE_A	【商品/菜品真实售价事实】\n- 商品名称：秘制雪花炭烤牛小排 (SKU-BBQ-001)\n- 品类：招牌牛肉现切系列\n- 统一门市标价：¥88.00 / 份\n- 高新万达店专属特惠价：¥68.00 / 份 (限时享 77折特惠)\n- 卖点提炼与口播钩子：精选谷饲雪花牛小排，现切现烤滋滋冒油，外焦里嫩爆汁浓郁！	{"sku": "SKU-BBQ-001", "storePrice": 68.00, "discountPct": 23, "standardPrice": 88.00}	1	\N	t	2026-11-04 10:01:48.989132+00	2026-11-04 10:01:48.989132+00
5	tenant_default	1	AUDIENCE_PROFILE	AUD-001	核心受众画像 · 同城情侣与闺蜜聚餐心理事实	GRADE_A	【目标受众决策心理事实】\n- 人群标签：同城年轻情侣、闺蜜周末品质聚餐 (20-35岁都市青年)\n- 核心消费痛点：同城普通烤肉肉质柴且不新鲜、用餐环境嘈杂油烟大破坏约会体验。\n- 核心购买动机：原切品质牛肉肉质鲜嫩肉眼可见、排烟吸风设备高级不留异味、拍照出片氛围感佳。\n- 决策顾虑点：周末用餐高峰期是否需要排队等位、性价比与人均消费。\n- 推荐片尾行动号召 (CTA)：点击左下角一键预约高新万达店情侣景观位，免排队再送主厨手熬鲜果柠檬茶！	{"scene": "周末约会/闺蜜小聚", "targetAge": "20-35"}	1	\N	t	2026-11-04 10:01:48.989132+00	2026-11-04 10:01:48.989132+00
6	tenant_default	1	CAMPAIGN_OFFER	CMP-202611-01	当前生效营销活动 · 周末双人欢聚立减40时效事实	GRADE_A	【限时营销活动与优惠时效事实 (AI安全守卫已通过)】\n- 活动编号：CMP-202611-01\n- 活动主题：炭火慢烤鲜肉季 · 周末双人欢聚立减40\n- 优惠细则：到店消费满200元立减40元，附赠主厨手熬鲜果柠檬茶2杯，仅限高新万达旗舰店堂食使用。\n- 适用门店：高新万达旗舰店\n- 有效期起止：2026-11-03 至 2026-12-04 (当前处于生效期内，剩余配额 142 份)\n- 时效安全守卫状态：VALID (大模型可安全引用，绝无价格幻觉)	{"discount": 40, "offerType": "FULL_REDUCTION", "campaignCode": "CMP-202611-01"}	1	2026-12-04 15:59:59+00	t	2026-11-04 10:01:48.989132+00	2026-11-04 10:01:48.989132+00
\.


--
-- Data for Name: audience_profile; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.audience_profile (id, tenant_id, merchant_id, brand_id, name, demographics, pain_points, buying_motivation, hesitations, suggested_cta, status, created_at, updated_at) FROM stdin;
1	tenant_default	1	1	同城年轻情侣与闺蜜品质聚餐	22-35岁高新园区都市白领，注重食材品质与探店拍照出片	["外卖吃腻了想吃顿好的又怕踩雷","担心烤肉店使用合成冻肉油脂发腻","排队动辄1小时极度消耗耐心"]	["现切安格斯鲜肉品质看得见","露台观景位拍照出片率高","秘制鲜熬果酱清爽解腻"]	["周末高峰期万达车位紧张","包厢是否设有最低消费门槛"]	“点击左下角一键预约高新万达店观景包厢，到店送招牌无菌蛋拌牛肉一份！”	ACTIVE	2026-11-04 09:40:51.748177+00	2026-11-04 09:40:51.748177+00
2	tenant_default	2	2	7-14岁青少儿科技启蒙与培优家长	30-45岁注重孩子综合逻辑素养与AI未来竞争力的家庭	["孩子沉迷手机游戏无法自拔","市面编程课以纯玩积木为主缺乏算法教研","担心学不会半途而废浪费资金"]	["清北名师双师授课体系过硬","能亲手开发可交互的AI小游戏激发成就感","教育部白名单全国竞赛辅导经验"]	["零基础孩子能否跟得上节奏","校区交通与课后辅导答疑机制"]	“立即预约中关村校区1对1名师AI试听课，免费领取《青少儿人工智能成长路线白皮书》！”	ACTIVE	2026-11-04 09:40:51.748177+00	2026-11-04 09:40:51.748177+00
\.


--
-- Data for Name: billing_subscription; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.billing_subscription (id, tenant_id, plan_name, compute_credits_total, compute_credits_used, expires_at, status) FROM stdin;
1	tenant_default	专业获客版	1000	60	\N	ACTIVE
\.


--
-- Data for Name: brand; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.brand (id, tenant_id, merchant_id, brand_code, name, slogan, positioning, brand_story, tone_voice, primary_color, secondary_color, logo_light_url, logo_dark_url, watermark_rule, recommended_words, forbidden_words, status, created_at, updated_at, is_deleted) FROM stdin;
1	tenant_default	1	BRD-001	鹿鸣炭火烤肉	炭火慢烤，鲜肉醇香	年轻轻奢聚餐首选炭火肉料理	\N	热情亲切	#E11D48	#BE123C	\N	\N	TOP_RIGHT	["现切鲜肉","秘制果酱","炭火慢烤","必吃榜"]	["速冻肉","合成肉","最便宜","第一"]	ACTIVE	2026-11-04 08:11:43.75525+00	2026-11-04 08:11:43.75525+00	0
2	tenant_default	2	BRD-94B7010A	星辰极客 AI 编程	开启孩子的人工智能第一课	专注7-16岁青少儿图灵编程与AI大模型应用实践	\N	专业亲切	#2563EB	#3B82F6	\N	\N	TOP_RIGHT	["启发式教学","少儿编程","图形化编程","算法启蒙","全国竞赛"]	["保送包过","提分神器","速成","第一名"]	ACTIVE	2026-11-04 08:20:36.199638+00	2026-11-04 08:20:36.199638+00	0
\.


--
-- Data for Name: campaign; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.campaign (id, tenant_id, merchant_id, brand_id, store_id, campaign_code, title, campaign_type, offer_details, banner_url, start_at, end_at, quota_limit, quota_remaining, status, created_at, updated_at) FROM stdin;
1	tenant_default	1	1	1	CMP-202611-01	炭火慢烤鲜肉季 · 周末双人欢聚立减40	DISCOUNT	到店消费满200元立减40元，附赠主厨手熬鲜果柠檬茶2杯，仅限高新万达旗舰店堂食使用。	\N	2026-11-03 09:40:51.749565+00	2026-12-04 09:40:51.749565+00	200	142	ACTIVE	2026-11-04 09:40:51.749565+00	2026-11-04 09:40:51.749565+00
2	tenant_default	2	2	2	CMP-202611-02	人工智能冬令营体验周 · 9.9元名师启蒙特惠	TRIAL	原价299元Python & AI趣味体验课，限时秒杀仅需9.9元，包含90分钟上机实战+逻辑评估报告。	\N	2026-11-02 09:40:51.749565+00	2026-11-19 09:40:51.749565+00	50	18	ACTIVE	2026-11-04 09:40:51.749565+00	2026-11-04 09:40:51.749565+00
\.


--
-- Data for Name: crm_customer_lead; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.crm_customer_lead (id, tenant_id, customer_name, phone, channel, intention, consult_content, status, created_at) FROM stdin;
\.


--
-- Data for Name: ct_script; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.ct_script (id, tenant_id, topic_id, title, duration, cta, created_at) FROM stdin;
\.


--
-- Data for Name: ct_script_scene; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.ct_script_scene (id, script_id, scene_index, duration, shot, visual, voiceover, subtitle) FROM stdin;
\.


--
-- Data for Name: ct_topic; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.ct_topic (id, tenant_id, title, industry, target_audience, hook, score, status, created_at) FROM stdin;
\.


--
-- Data for Name: knowledge_base; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.knowledge_base (id, tenant_id, name, industry, description, created_at) FROM stdin;
\.


--
-- Data for Name: knowledge_chunk; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.knowledge_chunk (id, tenant_id, doc_id, industry_code, chunk_index, chunk_content, token_count, embedding, metadata, created_at) FROM stdin;
1	tenant_default	1	FOOD_BEVERAGE	1	【前3秒黄金食欲镜头规范】餐饮短视频开头前3秒流失率高达70%，必须使用微距特写展示食材的新鲜度与热气烟火感，例如现切牛肉的大理石纹理在炭火上8秒变色滋滋冒油的镜头，配合第一视角沉浸式环境。	95	[0.0998,0.1987,0.2955,0.3894,0.4794,0.5646,0.6442,0.7174,0.7833,0.8415,0.8912,0.932,0.9636,0.9854,0.9975,0.9996,0.9917,0.9738,0.9463,0.9093,0.8632,0.8085,0.7457,0.6755,0.5985,0.5155,0.4274,0.335,0.2392,0.1411,0.0416,-0.0584,-0.1577,-0.2555,-0.3508,-0.4425,-0.5298,-0.6119,-0.6878,-0.7568,-0.8183,-0.8716,-0.9162,-0.9516,-0.9775,-0.9937,-0.9999,-0.9962,-0.9825,-0.9589,-0.9258,-0.8835,-0.8323,-0.7728,-0.7055,-0.6313,-0.5507,-0.4646,-0.3739,-0.2794,-0.1822,-0.0831,0.0168,0.1165,0.2151,0.3115,0.4048,0.4941,0.5784,0.657,0.729,0.7937,0.8504,0.8987,0.938,0.9679,0.9882,0.9985,0.9989,0.9894,0.9699,0.9407,0.9022,0.8546,0.7985,0.7344,0.663,0.5849,0.501,0.4121,0.3191,0.2229,0.1245,0.0248,-0.0752,-0.1743,-0.2718,-0.3665,-0.4575,-0.544,-0.6251,-0.6999,-0.7677,-0.8278,-0.8797,-0.9228,-0.9566,-0.9809,-0.9954,-1,-0.9946,-0.9792,-0.954,-0.9193,-0.8755,-0.8228,-0.762,-0.6935,-0.6181,-0.5366,-0.4496,-0.3582,-0.2632,-0.1656,-0.0663,0.0336,0.1332,0.2315,0.3275,0.4202,0.5087,0.5921,0.6696,0.7404,0.8038,0.8592,0.906,0.9437,0.972,0.9906,0.9993,0.998,0.9868,0.9657,0.9349,0.8948,0.8457,0.7883,0.7229,0.6503,0.5712,0.4864,0.3967,0.3031,0.2065,0.1078,0.008,-0.0919,-0.1909,-0.2879,-0.3821,-0.4724,-0.5581,-0.6381,-0.7118,-0.7784,-0.8371,-0.8876,-0.9291,-0.9614,-0.9841,-0.9969,-0.9998,-0.9927,-0.9756,-0.9488,-0.9126,-0.8672,-0.8132,-0.751,-0.6813,-0.6048,-0.5223,-0.4346,-0.3425,-0.247,-0.149,-0.0495,0.0504,0.1499,0.2478,0.3433,0.4354,0.5231,0.6055,0.682,0.7516,0.8137,0.8676,0.9129,0.9491,0.9758,0.9928,0.9998,0.9968,0.9839,0.9612,0.9288,0.8872,0.8367,0.7778,0.7112,0.6374,0.5573,0.4716,0.3813,0.2871,0.19,0.091,-0.0089,-0.1086,-0.2073,-0.304,-0.3976,-0.4872,-0.5719,-0.651,-0.7235,-0.7888,-0.8462,-0.8952,-0.9352,-0.9659,-0.9869,-0.9981,-0.9993,-0.9905,-0.9718,-0.9434,-0.9056,-0.8587,-0.8033,-0.7398,-0.6689,-0.5914,-0.5079,-0.4194,-0.3266,-0.2306,-0.1324,-0.0327,0.0672,0.1665,0.2641,0.3591,0.4504,0.5373,0.6188,0.6942,0.7626,0.8233,0.8759,0.9197,0.9543,0.9794,0.9946,1,0.9954,0.9808,0.9564,0.9224,0.8793,0.8273,0.7671,0.6992,0.6244,0.5433,0.4567,0.3657,0.2709,0.1735,0.0743,-0.0257,-0.1253,-0.2238,-0.3199,-0.4129,-0.5018,-0.5856,-0.6636,-0.735,-0.799,-0.8551,-0.9026,-0.941,-0.9701,-0.9895,-0.999,-0.9985,-0.988,-0.9677,-0.9377,-0.8983,-0.85,-0.7931,-0.7284,-0.6563,-0.5777,-0.4933,-0.404,-0.3107,-0.2143,-0.1157,-0.0159,0.084,0.183,0.2803,0.3747,0.4654,0.5514,0.632,0.7062,0.7733,0.8328,0.8839,0.9262,0.9592,0.9826,0.9962,0.9999,0.9936,0.9773,0.9513,0.9158,0.8711,0.8178,0.7562,0.6871,0.6112,0.5291,0.4417,0.35,0.2547,0.1569,0.0575,-0.0425,-0.142,-0.2401,-0.3358,-0.4282,-0.5163,-0.5992,-0.6761,-0.7463,-0.809,-0.8637,-0.9097,-0.9466,-0.974,-0.9918,-0.9996,-0.9974,-0.9853,-0.9633,-0.9317,-0.8908,-0.841,-0.7828,-0.7167,-0.6435,-0.5639,-0.4786,-0.3886,-0.2947,-0.1978,-0.0989,0.0009,0.1007,0.1995,0.2964,0.3902,0.4802,0.5654,0.6449,0.718,0.7839,0.842,0.8916,0.9324,0.9638,0.9856,0.9976,0.9995,0.9915,0.9736,0.946,0.9089,0.8628,0.808,0.7451,0.6748,0.5978,0.5147,0.4266,0.3342,0.2384,0.1402,0.0407,-0.0593,-0.1586,-0.2564,-0.3516,-0.4433,-0.5306,-0.6126,-0.6884,-0.7574,-0.8188,-0.872,-0.9165,-0.9519,-0.9777,-0.9938,-0.9999,-0.9961,-0.9823,-0.9587,-0.9255,-0.883,-0.8318,-0.7722,-0.7049,-0.6306,-0.5499,-0.4638,-0.3731,-0.2786,-0.1813,-0.0822,0.0177,0.1174,0.216,0.3124,0.4057,0.4949,0.5792,0.6577,0.7296,0.7942,0.8509,0.8991,0.9383,0.9681,0.9883,0.9986,0.9989,0.9892,0.9697,0.9404,0.9018,0.8541,0.798,0.7338,0.6623,0.5842,0.5003,0.4113,0.3183,0.222,0.1236,0.0239,-0.076,-0.1752,-0.2726,-0.3673,-0.4583,-0.5448,-0.6258,-0.7005,-0.7683,-0.8283,-0.8801,-0.9231,-0.9569,-0.9811,-0.9955,-1,-0.9945,-0.979,-0.9538,-0.919,-0.875,-0.8223,-0.7614,-0.6929,-0.6174,-0.5358,-0.4489,-0.3574,-0.2624,-0.1647,-0.0654,0.0345,0.1341,0.2324,0.3283,0.421,0.5094,0.5928,0.6702,0.741,0.8043,0.8596,0.9063,0.944,0.9722,0.9907,0.9993,0.998,0.9866,0.9654,0.9346,0.8944,0.8453,0.7877,0.7223,0.6496,0.5705,0.4856,0.3959,0.3023,0.2056,0.1069,0.0071,-0.0928,-0.1917,-0.2888,-0.3829,-0.4732,-0.5588,-0.6388,-0.7124,-0.7789,-0.8376,-0.888,-0.9295,-0.9616,-0.9842,-0.997,-0.9998,-0.9926,-0.9754,-0.9486,-0.9122,-0.8668,-0.8126,-0.7504,-0.6807,-0.6041,-0.5216,-0.4338,-0.3416,-0.2461,-0.1481,-0.0486,0.0513,0.1508,0.2487,0.3441,0.4362,0.5238,0.6062,0.6826,0.7522,0.8142,0.8681,0.9133,0.9494,0.976,0.9929,0.9998,0.9968,0.9837,0.9609,0.9285,0.8867,0.8362,0.7772,0.7105,0.6367,0.5566,0.4709,0.3804,0.2862,0.1891,0.0901,-0.0097,-0.1095,-0.2082,-0.3048,-0.3984,-0.4879,-0.5727,-0.6516,-0.7241,-0.7893,-0.8467,-0.8956,-0.9355,-0.9661,-0.9871,-0.9981,-0.9992,-0.9904,-0.9716,-0.9431,-0.9052,-0.8583,-0.8027,-0.7392,-0.6682,-0.5906,-0.5071,-0.4186,-0.3258,-0.2298,-0.1315,-0.0318,0.0681,0.1674,0.2649,0.3599,0.4512,0.5381,0.6195,0.6948,0.7631,0.8238,0.8763,0.92,0.9546,0.9795,0.9947,1,0.9953,0.9806,0.9561,0.9221,0.8788,0.8268,0.7665,0.6986,0.6237,0.5425,0.456,0.3648,0.2701,0.1726,0.0734,-0.0266,-0.1262,-0.2246,-0.3208,-0.4137,-0.5026,-0.5864,-0.6643,-0.7356,-0.7996,-0.8555,-0.9029,-0.9413,-0.9703,-0.9896,-0.999,-0.9984,-0.9879,-0.9675,-0.9374,-0.8979,-0.8495,-0.7926,-0.7278,-0.6556,-0.577,-0.4926,-0.4032,-0.3099,-0.2134,-0.1148,-0.015,0.0849,0.1839,0.2811,0.3755,0.4662,0.5522,0.6326,0.7068,0.7739,0.8333,0.8843,0.9265,0.9594,0.9828,0.9963,0.9999,0.9935,0.9772,0.9511,0.9155,0.8707,0.8173,0.7556,0.6865,0.6105,0.5283,0.4409,0.3491,0.2538,0.156,0.0566,-0.0434,-0.1429,-0.241,-0.3367,-0.429,-0.517,-0.5999,-0.6768,-0.7469,-0.8095,-0.8641,-0.91,-0.9469,-0.9742,-0.9919,-0.9996,-0.9974,-0.9851,-0.9631,-0.9314,-0.8904,-0.8405,-0.7822,-0.7161,-0.6429,-0.5632,-0.4779,-0.3878,-0.2938,-0.1969,-0.0981,0.0018,0.1016,0.2004,0.2972,0.3911,0.481,0.5661,0.6456,0.7186,0.7844,0.8424,0.892,0.9327,0.964,0.9858]	{"section": "视觉镜头", "keywords": ["食欲", "微距", "炭火", "鲜肉"]}	2026-11-04 13:43:24.972135+00
2	tenant_default	1	FOOD_BEVERAGE	2	【到店转化与价格安全守卫】短视频片尾CTA必须精准匹配门店当前有效活动，严禁虚构满减金额。推荐使用“满200减40”、“到店赠主厨特调饮品”等明确诱因，并在台词中清楚告知物理门店商圈与停车场指引。	88	[0.9888,0.9553,0.9004,0.8253,0.7317,0.6216,0.4976,0.3624,0.219,0.0707,-0.0791,-0.2272,-0.3702,-0.5048,-0.6282,-0.7374,-0.8301,-0.9041,-0.9578,-0.99,-1,-0.9875,-0.9528,-0.8968,-0.8206,-0.7259,-0.615,-0.4903,-0.3545,-0.2108,-0.0623,0.0875,0.2354,0.378,0.5121,0.6347,0.743,0.8347,0.9076,0.9602,0.9911,0.9999,0.9861,0.9502,0.893,0.8157,0.7201,0.6084,0.4829,0.3466,0.2026,0.054,-0.0959,-0.2435,-0.3857,-0.5193,-0.6412,-0.7486,-0.8393,-0.9111,-0.9625,-0.9922,-0.9997,-0.9847,-0.9476,-0.8892,-0.8108,-0.7143,-0.6017,-0.4755,-0.3387,-0.1943,-0.0456,0.1042,0.2517,0.3935,0.5265,0.6476,0.7542,0.8439,0.9146,0.9647,0.9932,0.9994,0.9832,0.9449,0.8853,0.8059,0.7084,0.5949,0.4681,0.3308,0.1861,0.0372,-0.1126,-0.2598,-0.4012,-0.5336,-0.654,-0.7597,-0.8483,-0.9179,-0.9669,-0.9942,-0.9991,-0.9816,-0.9421,-0.8814,-0.8009,-0.7024,-0.5881,-0.4607,-0.3229,-0.1778,-0.0288,0.1209,0.2679,0.4089,0.5407,0.6603,0.7651,0.8528,0.9212,0.969,0.995,0.9987,0.98,0.9392,0.8774,0.7958,0.6964,0.5813,0.4532,0.3149,0.1695,0.0204,-0.1293,-0.276,-0.4166,-0.5477,-0.6666,-0.7705,-0.8571,-0.9245,-0.9711,-0.9958,-0.9983,-0.9783,-0.9363,-0.8733,-0.7907,-0.6903,-0.5745,-0.4457,-0.3069,-0.1612,-0.0119,0.1376,0.2841,0.4242,0.5547,0.6729,0.7758,0.8614,0.9276,0.973,0.9966,0.9977,0.9765,0.9333,0.8692,0.7855,0.6842,0.5676,0.4381,0.2989,0.1529,0.0035,-0.1459,-0.2921,-0.4318,-0.5617,-0.679,-0.7811,-0.8657,-0.9308,-0.9749,-0.9972,-0.9971,-0.9746,-0.9303,-0.865,-0.7803,-0.6781,-0.5606,-0.4306,-0.2909,-0.1446,0.0049,0.1543,0.3002,0.4393,0.5687,0.6852,0.7863,0.8698,0.9338,0.9768,0.9978,0.9965,0.9727,0.9271,0.8607,0.775,0.6719,0.5536,0.423,0.2828,0.1363,-0.0133,-0.1626,-0.3082,-0.4469,-0.5756,-0.6913,-0.7915,-0.874,-0.9368,-0.9785,-0.9983,-0.9957,-0.9707,-0.924,-0.8564,-0.7697,-0.6656,-0.5466,-0.4153,-0.2747,-0.128,0.0217,0.1708,0.3162,0.4544,0.5824,0.6973,0.7966,0.878,0.9397,0.9802,0.9988,0.9949,0.9687,0.9207,0.8521,0.7643,0.6593,0.5396,0.4077,0.2666,0.1196,-0.0301,-0.1791,-0.3241,-0.4619,-0.5892,-0.7033,-0.8017,-0.882,-0.9425,-0.9819,-0.9992,-0.994,-0.9666,-0.9174,-0.8476,-0.7588,-0.653,-0.5325,-0.4,-0.2585,-0.1113,0.0385,0.1874,0.3321,0.4693,0.596,0.7093,0.8067,0.8859,0.9453,0.9834,0.9995,0.9931,0.9644,0.914,0.8431,0.7533,0.6466,0.5253,0.3923,0.2504,0.1029,-0.0469,-0.1956,-0.34,-0.4767,-0.6027,-0.7152,-0.8116,-0.8898,-0.948,-0.9849,-0.9997,-0.9921,-0.9621,-0.9106,-0.8386,-0.7478,-0.6401,-0.5181,-0.3845,-0.2423,-0.0945,0.0553,0.2039,0.3479,0.4841,0.6094,0.721,0.8165,0.8936,0.9506,0.9863,0.9999,0.991,0.9598,0.9071,0.834,0.7422,0.6337,0.5109,0.3767,0.2341,0.0862,-0.0637,-0.2121,-0.3558,-0.4914,-0.6161,-0.7268,-0.8213,-0.8973,-0.9532,-0.9877,-1,-0.9898,-0.9574,-0.9035,-0.8293,-0.7365,-0.6271,-0.5037,-0.3689,-0.2259,-0.0778,0.0721,0.2203,0.3636,0.4987,0.6227,0.7326,0.8261,0.901,0.9557,0.989,1,0.9886,0.9549,0.8999,0.8246,0.7308,0.6206,0.4964,0.3611,0.2177,0.0694,-0.0804,-0.2285,-0.3714,-0.506,-0.6292,-0.7383,-0.8308,-0.9046,-0.9582,-0.9902,-1,-0.9873,-0.9524,-0.8962,-0.8198,-0.725,-0.614,-0.4891,-0.3533,-0.2095,-0.061,0.0888,0.2367,0.3792,0.5132,0.6357,0.7439,0.8354,0.9082,0.9605,0.9913,0.9998,0.9859,0.9498,0.8924,0.815,0.7192,0.6073,0.4817,0.3454,0.2013,0.0526,-0.0972,-0.2448,-0.387,-0.5204,-0.6422,-0.7495,-0.84,-0.9117,-0.9628,-0.9924,-0.9996,-0.9845,-0.9472,-0.8886,-0.8101,-0.7133,-0.6006,-0.4744,-0.3375,-0.193,-0.0442,0.1056,0.253,0.3947,0.5276,0.6486,0.7551,0.8446,0.9151,0.9651,0.9934,0.9994,0.9829,0.9444,0.8847,0.8051,0.7074,0.5938,0.4669,0.3296,0.1848,0.0358,-0.1139,-0.2611,-0.4024,-0.5347,-0.655,-0.7606,-0.849,-0.9185,-0.9673,-0.9943,-0.9991,-0.9814,-0.9416,-0.8807,-0.8001,-0.7014,-0.5871,-0.4595,-0.3216,-0.1765,-0.0274,0.1223,0.2692,0.4101,0.5418,0.6613,0.766,0.8535,0.9218,0.9694,0.9952,0.9987,0.9797,0.9388,0.8767,0.795,0.6954,0.5802,0.452,0.3136,0.1682,0.019,-0.1306,-0.2773,-0.4178,-0.5488,-0.6676,-0.7714,-0.8578,-0.925,-0.9714,-0.996,-0.9982,-0.978,-0.9358,-0.8727,-0.7899,-0.6894,-0.5734,-0.4445,-0.3056,-0.1599,-0.0106,0.1389,0.2854,0.4254,0.5559,0.6738,0.7767,0.8621,0.9281,0.9733,0.9967,0.9976,0.9762,0.9328,0.8685,0.7847,0.6833,0.5665,0.437,0.2976,0.1516,0.0022,-0.1473,-0.2934,-0.433,-0.5628,-0.68,-0.782,-0.8663,-0.9312,-0.9752,-0.9973,-0.997,-0.9743,-0.9298,-0.8643,-0.7795,-0.6771,-0.5595,-0.4294,-0.2896,-0.1433,0.0062,0.1556,0.3014,0.4405,0.5698,0.6862,0.7872,0.8705,0.9343,0.9771,0.9979,0.9964,0.9724,0.9266,0.8601,0.7742,0.6709,0.5525,0.4218,0.2815,0.135,-0.0146,-0.1639,-0.3094,-0.4481,-0.5766,-0.6923,-0.7923,-0.8746,-0.9372,-0.9788,-0.9984,-0.9956,-0.9704,-0.9235,-0.8557,-0.7688,-0.6646,-0.5455,-0.4141,-0.2735,-0.1266,0.023,0.1722,0.3174,0.4556,0.5835,0.6983,0.7974,0.8786,0.9401,0.9805,0.9989,0.9948,0.9684,0.9202,0.8514,0.7634,0.6583,0.5384,0.4065,0.2654,0.1183,-0.0314,-0.1804,-0.3254,-0.463,-0.5903,-0.7043,-0.8025,-0.8826,-0.943,-0.9821,-0.9992,-0.9939,-0.9662,-0.9169,-0.8469,-0.758,-0.652,-0.5313,-0.3988,-0.2572,-0.1099,0.0398,0.1887,0.3333,0.4705,0.5971,0.7102,0.8075,0.8865,0.9457,0.9837,0.9995,0.9929,0.964,0.9135,0.8424,0.7524,0.6456,0.5242,0.391,0.2491,0.1016,-0.0482,-0.1969,-0.3412,-0.4779,-0.6038,-0.7161,-0.8124,-0.8904,-0.9484,-0.9851,-0.9997,-0.9919,-0.9618,-0.91,-0.8379,-0.7469,-0.6391,-0.517,-0.3833,-0.241,-0.0932,0.0566,0.2052,0.3491,0.4852,0.6105,0.722,0.8173,0.8942,0.9511,0.9866,0.9999,0.9908,0.9594,0.9065,0.8332,0.7413,0.6326,0.5098,0.3755,0.2328,0.0848,-0.065,-0.2134,-0.357,-0.4926,-0.6171,-0.7278,-0.8221,-0.8979,-0.9536,-0.9879,-1,-0.9896,-0.957,-0.9029,-0.8286,-0.7356,-0.6261,-0.5025,-0.3677,-0.2246,-0.0765,0.0734,0.2216,0.3648,0.4999,0.6237,0.7335,0.8268,0.9016,0.9561,0.9892,1,0.9884,0.9545,0.8993,0.8238,0.7299,0.6195,0.4953,0.3599,0.2164,0.0681,-0.0818,-0.2298,-0.3727,-0.5071]	{"section": "转化CTA", "keywords": ["优惠", "满减", "门店指引", "时效守卫"]}	2026-11-04 13:43:24.975657+00
3	tenant_default	2	TEEN_EDUCATION	1	【解决家长育儿焦虑】青少儿素质教育内容营销中，痛点切入比功能介绍转化率高出3倍。重点切入“孩子沉迷手机游戏”、“做题粗心没有条理”。向家长展示编程是培养逻辑思维的最有效载体，孩子能从玩游戏变成做游戏。	92	[0.2474,0.4794,0.6816,0.8415,0.949,0.9975,0.984,0.9093,0.7781,0.5985,0.3817,0.1411,-0.1082,-0.3508,-0.5716,-0.7568,-0.895,-0.9775,-0.9993,-0.9589,-0.8589,-0.7055,-0.5083,-0.2794,-0.0332,0.2151,0.45,0.657,0.8231,0.938,0.9946,0.9894,0.9226,0.7985,0.6247,0.4121,0.1739,-0.0752,-0.3195,-0.544,-0.7347,-0.8797,-0.97,-1,-0.9678,-0.8755,-0.7287,-0.5366,-0.3111,-0.0663,0.1826,0.4202,0.6316,0.8038,0.926,0.9906,0.9936,0.9349,0.818,0.6503,0.4421,0.2065,-0.042,-0.2879,-0.5159,-0.7118,-0.8634,-0.9614,-0.9996,-0.9756,-0.891,-0.751,-0.5643,-0.3425,-0.0994,0.1499,0.3898,0.6055,0.7836,0.9129,0.9855,0.9968,0.9462,0.8367,0.6751,0.4716,0.2388,-0.0089,-0.256,-0.4872,-0.6881,-0.8462,-0.9517,-0.9981,-0.9824,-0.9056,-0.7725,-0.5914,-0.3735,-0.1324,0.117,0.3591,0.5788,0.7626,0.8989,0.9794,0.9989,0.9564,0.8544,0.6992,0.5006,0.2709,0.0243,-0.2238,-0.4579,-0.6636,-0.8281,-0.941,-0.9955,-0.988,-0.9192,-0.7931,-0.6178,-0.404,-0.1652,0.084,0.3279,0.5514,0.7407,0.8839,0.9721,0.9999,0.9655,0.8711,0.7226,0.5291,0.3027,0.0575,-0.1913,-0.4282,-0.6384,-0.809,-0.9293,-0.9918,-0.9926,-0.9317,-0.8129,-0.6435,-0.4342,-0.1978,0.0509,0.2964,0.5234,0.718,0.8679,0.9638,0.9998,0.9736,0.887,0.7451,0.5569,0.3342,0.0906,-0.1586,-0.398,-0.6126,-0.7891,-0.9165,-0.987,-0.9961,-0.9433,-0.8318,-0.6686,-0.4638,-0.2302,0.0177,0.2645,0.4949,0.6945,0.8509,0.9544,0.9986,0.9807,0.9018,0.7668,0.5842,0.3652,0.1236,-0.1258,-0.3673,-0.586,-0.7683,-0.9027,-0.9811,-0.9985,-0.9538,-0.8497,-0.6929,-0.493,-0.2624,-0.0155,0.2324,0.4658,0.6702,0.833,0.944,0.9963,0.9866,0.9156,0.7877,0.6108,0.3959,0.1564,-0.0928,-0.3362,-0.5588,-0.7466,-0.888,-0.9741,-0.9998,-0.9632,-0.8668,-0.7164,-0.5216,-0.2942,-0.0486,0.2,0.4362,0.6452,0.8142,0.9325,0.9929,0.9915,0.9285,0.8077,0.6367,0.4262,0.1891,-0.0597,-0.3048,-0.531,-0.7241,-0.8722,-0.9661,-0.9999,-0.9716,-0.8828,-0.7392,-0.5496,-0.3258,-0.0818,0.1674,0.4061,0.6195,0.7945,0.92,0.9884,0.9953,0.9403,0.8268,0.662,0.456,0.2216,-0.0266,-0.273,-0.5026,-0.7008,-0.8555,-0.957,-0.999,-0.9789,-0.8979,-0.7611,-0.577,-0.357,-0.1148,0.1346,0.3755,0.5931,0.7739,0.9065,0.9828,0.9979,0.9511,0.845,0.6865,0.4852,0.2538,0.0066,-0.241,-0.4736,-0.6768,-0.8379,-0.9469,-0.997,-0.9851,-0.912,-0.7822,-0.6038,-0.3878,-0.1477,0.1016,0.3446,0.5661,0.7525,0.892,0.9761,0.9995,0.9608,0.8623,0.7102,0.514,0.2858,0.0398,-0.2086,-0.4441,-0.652,-0.8193,-0.9357,-0.9939,-0.9903,-0.9251,-0.8025,-0.6299,-0.4182,-0.1804,0.0685,0.3132,0.5384,0.7302,0.8765,0.9684,1,0.9695,0.8786,0.7332,0.5422,0.3174,0.0729,-0.1761,-0.4141,-0.6265,-0.7998,-0.9235,-0.9897,-0.9944,-0.9372,-0.8218,-0.6553,-0.4481,-0.213,0.0354,0.2815,0.5102,0.7071,0.8601,0.9596,0.9994,0.9771,0.894,0.7553,0.5697,0.3487,0.106,-0.1433,-0.3837,-0.6002,-0.7795,-0.9102,-0.9844,-0.9973,-0.9483,-0.8403,-0.68,-0.4775,-0.2453,0.0022,0.2496,0.4814,0.6833,0.8427,0.9497,0.9976,0.9836,0.9084,0.7767,0.5967,0.3796,0.1389,-0.1104,-0.3529,-0.5734,-0.7583,-0.896,-0.978,-0.9992,-0.9583,-0.8578,-0.704,-0.5064,-0.2773,-0.031,0.2173,0.452,0.6587,0.8243,0.9388,0.9948,0.989,0.9217,0.7971,0.623,0.4101,0.1717,-0.0774,-0.3216,-0.5459,-0.7362,-0.8807,-0.9705,-1,-0.9672,-0.8744,-0.7271,-0.5347,-0.309,-0.0641,0.1848,0.4222,0.6333,0.8051,0.9268,0.9909,0.9934,0.9341,0.8167,0.6486,0.4401,0.2043,-0.0442,-0.29,-0.5178,-0.7133,-0.8646,-0.962,-0.9996,-0.9751,-0.89,-0.7495,-0.5624,-0.3404,-0.0972,0.1521,0.3919,0.6073,0.785,0.9138,0.9859,0.9967,0.9454,0.8354,0.6735,0.4697,0.2367,-0.0111,-0.2581,-0.4891,-0.6897,-0.8474,-0.9524,-0.9982,-0.982,-0.9046,-0.7711,-0.5896,-0.3714,-0.1302,0.1192,0.3611,0.5806,0.764,0.8999,0.9798,0.9988,0.9557,0.8532,0.6977,0.4987,0.2688,0.0221,-0.2259,-0.4599,-0.6653,-0.8293,-0.9418,-0.9957,-0.9877,-0.9183,-0.7918,-0.616,-0.402,-0.163,0.0862,0.33,0.5533,0.7422,0.8849,0.9726,0.9999,0.965,0.87,0.721,0.5272,0.3006,0.0553,-0.1935,-0.4302,-0.6402,-0.8103,-0.9301,-0.9921,-0.9923,-0.9309,-0.8116,-0.6418,-0.4322,-0.1956,0.0531,0.2985,0.5253,0.7195,0.869,0.9644,0.9998,0.9731,0.8859,0.7436,0.5551,0.3321,0.0884,-0.1608,-0.4,-0.6143,-0.7904,-0.9174,-0.9873,-0.9959,-0.9425,-0.8305,-0.6669,-0.4618,-0.2281,0.0199,0.2667,0.4968,0.6961,0.8521,0.9551,0.9987,0.9802,0.9008,0.7654,0.5824,0.3632,0.1214,-0.128,-0.3694,-0.5878,-0.7697,-0.9037,-0.9815,-0.9983,-0.9531,-0.8486,-0.6913,-0.491,-0.2602,-0.0133,0.2345,0.4677,0.6719,0.8342,0.9447,0.9965,0.9863,0.9147,0.7863,0.609,0.3939,0.1542,-0.095,-0.3383,-0.5606,-0.7481,-0.889,-0.9746,-0.9997,-0.9626,-0.8657,-0.7149,-0.5197,-0.2921,-0.0464,0.2021,0.4382,0.6469,0.8155,0.9333,0.9931,0.9912,0.9276,0.8064,0.635,0.4242,0.1869,-0.0619,-0.3069,-0.5328,-0.7256,-0.8733,-0.9667,-1,-0.9711,-0.8818,-0.7377,-0.5477,-0.3237,-0.0795,0.1695,0.4081,0.6213,0.7958,0.9209,0.9887,0.995,0.9395,0.8256,0.6603,0.454,0.2194,-0.0288,-0.2752,-0.5045,-0.7024,-0.8567,-0.9577,-0.9991,-0.9785,-0.8969,-0.7597,-0.5752,-0.3549,-0.1126,0.1368,0.3776,0.5949,0.7753,0.9075,0.9832,0.9978,0.9504,0.8438,0.6849,0.4833,0.2517,0.0044,-0.2431,-0.4756,-0.6784,-0.8391,-0.9476,-0.9972,-0.9848,-0.9111,-0.7808,-0.602,-0.3857,-0.1455,0.1038,0.3466,0.5679,0.7539,0.893,0.9766,0.9994,0.9602,0.8612,0.7087,0.5121,0.2836,0.0376,-0.2108,-0.4461,-0.6537,-0.8206,-0.9365,-0.9941,-0.99,-0.9243,-0.8011,-0.6282,-0.4161,-0.1782,0.0708,0.3153,0.5403,0.7317,0.8776,0.9689,1,0.9689,0.8776,0.7317,0.5403,0.3153,0.0707,-0.1783,-0.4162,-0.6282,-0.8012,-0.9243,-0.99,-0.9941,-0.9365,-0.8206,-0.6536,-0.4461,-0.2108,0.0376,0.2837,0.5121,0.7087,0.8612,0.9602,0.9994,0.9766,0.893,0.7539,0.5679,0.3466,0.1038,-0.1455,-0.3858,-0.602,-0.7809,-0.9111,-0.9848,-0.9972,-0.9476,-0.8391,-0.6784,-0.4755,-0.2431,0.0044,0.2517,0.4833,0.6849,0.8439,0.9504,0.9978,0.9832,0.9074,0.7753,0.5949,0.3776,0.1367,-0.1126,-0.3549]	{"section": "痛点共鸣", "keywords": ["育儿焦虑", "手机游戏", "逻辑思维", "自主开发"]}	2026-11-04 13:43:24.978009+00
\.


--
-- Data for Name: knowledge_document; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.knowledge_document (id, tenant_id, merchant_id, industry_code, doc_code, title, category, content, chunk_count, status, created_at, updated_at) FROM stdin;
1	tenant_default	\N	FOOD_BEVERAGE	DOC-FOOD-001	餐饮短视频获客实操白皮书 · 爆款分镜与完播率结构	INDUSTRY_STANDARD	餐饮类短视频的核心是食欲刺激与同城到店。黄金前3秒必须出现高能微距画面（如炭火爆油、现切鲜肉大理石纹路、芝士拉丝）。中间段展示原切品质背书与就餐氛围。片尾必须挂载具体到店优惠（如满减、赠送招牌菜）并引导同城团购。	2	INDEXED	2026-11-04 13:43:24.970729+00	2026-11-04 13:43:24.970729+00
2	tenant_default	\N	TEEN_EDUCATION	DOC-EDU-001	青少儿素质教育内容营销指南 · 痛点挖掘与信任构建	INDUSTRY_STANDARD	教育类短视频不能盲目说教，必须以家长日常育儿痛点切入（手机依赖、缺乏逻辑、粗心做错题）。通过展示学员自主开发游戏的成就感、清北双师备课体系、教育部白名单竞赛辅导实绩建立信任。转化端采用9.9元低门槛试听课包降低决策顾虑。	2	INDEXED	2026-11-04 13:43:24.970729+00	2026-11-04 13:43:24.970729+00
\.


--
-- Data for Name: knowledge_industry; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.knowledge_industry (id, industry_code, industry_name, icon_name, marketing_logic, recommended_hooks, trust_elements, is_active, created_at) FROM stdin;
1	FOOD_BEVERAGE	餐饮美食	Utensils	【餐饮短视频核心逻辑】以食欲刺激为第一法则，视觉放大“新鲜现做、滋滋冒油、拉丝爆汁”等微距画面；以“同城价格挑战/穷鬼套餐/反常识避坑”切入，建立“大众点评必吃榜/老字号慢熬配方”信任背书，片尾以“到店立减/送招牌特色菜/免排队特权”完成到店闭环。	["“90%来这家店的人都点错了，老饕才知道的隐藏神仙吃法是……”", "“千万别在饭点刷到这个视频！因为看完你绝对忍不住想立刻冲到店里……”", "“人均不到50，在核心商圈吃到撑？手把手教你把老板薅到心慌！”"]	["大众点评同城必吃榜认证", "日本兰皇无菌蛋与谷饲原切牛肉认证", "后厨明档现切现做看得见", "传承10年秘制手熬果酱无添加"]	t	2026-11-04 13:41:39.815057+00
2	BEAUTY_SALON	美业丽人	Sparkles	【美业短视频核心逻辑】以“前后极致对比（Before & After）”与“痛点审美救赎”为核心驱动；强调一客一用私密消毒、明码实价无隐形隐形推销消费；片尾通过“专属VIP名额/9.9元首单尝鲜体验券”激发低门槛预约。	["“黄黑皮女生选款式总踩雷显脏？这3款神仙显白配色照着做准没错！”", "“花了上千做美甲总翻车？学会这招看甲床形态，瞬间显手长一倍！”", "“谁说商圈高端美肤动辄几千？今天带你们体验人均几十块的光电水光！”"]	["仪器具备医疗器械注册备案凭证", "一对一私密包间与独立消毒包", "明码实价绝无任何隐形推销消费承诺", "主理人持有国家高级美甲/美肤技师认证"]	t	2026-11-04 13:41:39.815057+00
3	TEEN_EDUCATION	青少儿编程与素质教育	GraduationCap	【青少儿素质教育核心逻辑】以“解决家长育儿焦虑”为钩子（如孩子沉迷手机游戏、应试逻辑思维薄弱）；以“名校硕博名师双师授课、亲手开发趣味可交互AI游戏”建立成就感与信任；片尾引导“免费预约中关村校区1对1试听课，赠送《成长白皮书》”。	["“别再把手机当哄娃保姆了！教你一招，把孩子玩游戏的瘾变成写代码的超能力！”", "“为什么同龄孩子逻辑表达清晰、奥数上手快？其实关键在7岁前培养这个能力！”", "“教育部白名单竞赛近在眼前，你的孩子还在靠死记硬背刷题吗？”"]	["清华北大与中科院名校教研背景双师授课", "教育部白名单全国中小学编程竞赛获奖辅导经验", "自研趣味图形化向Python平滑过渡阶梯课程", "独立机房1对1小班名师答疑机制"]	t	2026-11-04 13:41:39.815057+00
4	PET_CARE	宠物生活与洗护	Dog	【宠物生活核心逻辑】以萌宠“洗护前后反差、搞笑治愈瞬间、猫咪SPA沉浸式享受”为视觉吸睛点；展示专业兽医级健康检查与低应激洗护流程；通过“首单9.9洗护/赠除螨微气泡SPA”引导同城铲屎官携宠到店。	["“家有掉毛怪每天扫地扫到崩溃？试试这套专业无应激深层去浮毛SPA！”", "“猫咪去宠物店洗澡总应激抓人？看我们如何用低应激手法把烈猫哄睡着！”", "“同城养宠家庭必看！商圈首家无笼式自由寄养体验究竟有多爽？”"]	["全透明无盲区洗护操作间", "全套日本进口微气泡低应激洗护设备", "洗护师持国际CKU高级洗护美容资格认证", "一宠一消毒紫外线环境防护"]	t	2026-11-04 13:41:39.815057+00
5	RETAIL_CHAIN	连锁商超与新消费	ShoppingBag	【连锁零售新消费核心逻辑】主打“源头直采、供应链砍掉中间商差价、闭眼入好物清单”；以极具视觉冲击的“开箱验货、同价位横向盲测”证明质价比；以“同城配送半小时达/周末满99减30”促成立即下单与到店自提。	["“逛了10年山姆和胖东来才发现，这5款宝藏零食的源头代工厂居然就在同城！”", "“同款大牌面霜原料成本才不到20块？今天教你闭眼入平替神仙好物！”", "“别再去超市买贵的水果了！全城源头冷链直采车今天直达门店，手慢无！”"]	["原产地直采可溯源品质防伪码", "假一赔万品质无忧保障", "同城1小时极速生鲜履约到家", "支持7天无理由退换"]	t	2026-11-04 13:41:39.815057+00
\.


--
-- Data for Name: marketing_speech_hook; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.marketing_speech_hook (id, industry_code, scene_type, title, speech_text, effectiveness_score, created_at) FROM stdin;
1	FOOD_BEVERAGE	HOOK_CURIOSITY	反常识隐藏吃法钩子	千万别在饭点划走！90%来我们店的人都不知道这个隐藏吃法，今天偷偷公开……	96	2026-11-04 13:41:39.818308+00
2	FOOD_BEVERAGE	HOOK_PAIN_POINT	外卖踩雷与合成肉痛点钩子	还在为周末情侣约会吃什么纠结发愁？担心普通烤肉用合成冻肉又柴又腻？	93	2026-11-04 13:41:39.818308+00
3	FOOD_BEVERAGE	HOOK_BENEFIT	商圈价格挑战性价比钩子	人均不到50，在核心商圈万达吃一顿现切炭烤鲜肉到底有多香？看完这篇省下一半预算！	95	2026-11-04 13:41:39.818308+00
4	FOOD_BEVERAGE	CTA_PROMOTION	限时满减与免排队促单	点击左下角一键预约观景包厢，到店满200立减40，限量剩余最后几十份手慢无！	97	2026-11-04 13:41:39.818308+00
5	TEEN_EDUCATION	HOOK_PAIN_POINT	孩子沉迷手机游戏痛点钩子	孩子整天抱着手机打游戏戒不掉？教你一招，把玩游戏的瘾变成写代码造游戏的核心竞争力！	98	2026-11-04 13:41:39.818308+00
6	TEEN_EDUCATION	CTA_PROMOTION	名师1对1试听课特惠引导	立即预约中关村旗舰校区1对1名师试听课，原价299限时只要9.9，还送《成长路线白皮书》！	94	2026-11-04 13:41:39.818308+00
7	BEAUTY_SALON	HOOK_PAIN_POINT	黄黑皮显脏翻车痛点钩子	做美甲又翻车显手黑？这三款专为亚洲黄黑皮研发的高级显白色，照着做绝不踩雷！	92	2026-11-04 13:41:39.818308+00
8	BEAUTY_SALON	CTA_PROMOTION	首单体验与VIP名额号召	现在点击左下角预约，本周首单体验立减50元，仅限前20位仙女姐姐！	91	2026-11-04 13:41:39.818308+00
9	FOOD_BEVERAGE	HOOK_CURIOSITY	反常识隐藏吃法钩子	千万别在饭点划走！90%来我们店的人都不知道这个隐藏吃法，今天偷偷公开……	96	2026-11-04 13:43:24.969386+00
10	FOOD_BEVERAGE	HOOK_PAIN_POINT	外卖踩雷与合成肉痛点钩子	还在为周末情侣约会吃什么纠结发愁？担心普通烤肉用合成冻肉又柴又腻？	93	2026-11-04 13:43:24.969386+00
11	FOOD_BEVERAGE	HOOK_BENEFIT	商圈价格挑战性价比钩子	人均不到50，在核心商圈万达吃一顿现切炭烤鲜肉到底有多香？看完这篇省下一半预算！	95	2026-11-04 13:43:24.969386+00
12	FOOD_BEVERAGE	CTA_PROMOTION	限时满减与免排队促单	点击左下角一键预约观景包厢，到店满200立减40，限量剩余最后几十份手慢无！	97	2026-11-04 13:43:24.969386+00
13	TEEN_EDUCATION	HOOK_PAIN_POINT	孩子沉迷手机游戏痛点钩子	孩子整天抱着手机打游戏戒不掉？教你一招，把玩游戏的瘾变成写代码造游戏的核心竞争力！	98	2026-11-04 13:43:24.969386+00
14	TEEN_EDUCATION	CTA_PROMOTION	名师1对1试听课特惠引导	立即预约中关村旗舰校区1对1名师试听课，原价299限时只要9.9，还送《成长路线白皮书》！	94	2026-11-04 13:43:24.969386+00
15	BEAUTY_SALON	HOOK_PAIN_POINT	黄黑皮显脏翻车痛点钩子	做美甲又翻车显手黑？这三款专为亚洲黄黑皮研发的高级显白色，照着做绝不踩雷！	92	2026-11-04 13:43:24.969386+00
16	BEAUTY_SALON	CTA_PROMOTION	首单体验与VIP名额号召	现在点击左下角预约，本周首单体验立减50元，仅限前20位仙女姐姐！	91	2026-11-04 13:43:24.969386+00
\.


--
-- Data for Name: md_media_asset; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.md_media_asset (id, tenant_id, file_name, file_url, file_type, file_size, duration, tags, created_at) FROM stdin;
\.


--
-- Data for Name: merchant; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.merchant (id, tenant_id, brand_name, industry_category, logo_url, created_at, merchant_code, name, display_name, industry_sub_category, country_code, city, address, default_timezone, default_currency, default_locale, contact_name, contact_phone, contact_email, description, business_license_no, status, completeness_score, missing_items, updated_at, is_deleted) FROM stdin;
1	tenant_default	鹿鸣炭火烤肉	餐饮美食	\N	2026-11-04 05:45:51.495606+00	MCH-001	鹿鸣餐饮管理有限公司	鹿鸣烤肉	\N	CN	西安市	\N	Asia/Shanghai	CNY	zh-CN	\N	\N	\N	\N	\N	ACTIVE	75	[]	2026-11-04 05:55:10.034529+00	0
2	tenant_default	星辰极客	教育培训	https://assets.videoreach.ai/logos/star-edu.png	2026-11-04 06:33:40.638426+00	MCH-42986E05	星辰教育培训集团	星辰少儿编程	青少儿素质教育	CN	北京市	海淀区中关村南大街1号	Asia/Shanghai	CNY	zh-CN	李老师	13911112222	contact@star-edu.com	星辰极客专注于7-16岁青少儿图形化编程与人工智能启蒙教育，全国已布局30+校区。	91110108MA000ABC12	ACTIVE	100	[]	2026-11-04 06:44:54.250671+00	0
\.


--
-- Data for Name: merchant_audit_log; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.merchant_audit_log (id, tenant_id, merchant_id, action, field_name, old_value, new_value, operator_id, operator_name, created_at) FROM stdin;
1	tenant_default	2	CREATE	\N	\N	新建商家档案: 星辰教育培训集团	user_1001	ManagerZhang	2026-11-04 06:33:41.510498+00
2	tenant_default	2	STATUS_CHANGE	status	ACTIVE	SUSPENDED (已暂停) 原因: 门店临时年度盘点装修	user_1001	ManagerZhang	2026-11-04 06:34:04.803469+00
3	tenant_default	2	STATUS_CHANGE	status	SUSPENDED	ACTIVE (正常运营) 原因: 运营主管恢复运营	user_1001	ManagerZhang	2026-11-04 06:44:54.532789+00
\.


--
-- Data for Name: pb_platform_account; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.pb_platform_account (id, tenant_id, platform, account_name, account_uid, access_token_encrypted, status) FROM stdin;
\.


--
-- Data for Name: pb_publish_task; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.pb_publish_task (id, tenant_id, render_task_id, platform, scheduled_at, status, publish_url, created_at) FROM stdin;
\.


--
-- Data for Name: product; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.product (id, tenant_id, merchant_id, brand_id, product_code, name, category, description, selling_points, standard_price, unit, image_url, status, created_at, updated_at) FROM stdin;
1	tenant_default	1	1	PRD-BBQ-01	招牌极佳级现切安格斯牛五花	经典招牌	谷饲150天安格斯原切牛五花，炭火快烤8秒即熟，油脂香气浓郁。	["谷饲150天","原切拒绝合成","大理石般雪花纹理","炭火8秒即享"]	68.00	份	\N	ACTIVE	2026-11-04 08:49:23.049856+00	2026-11-04 08:49:23.049856+00
2	tenant_default	1	1	PRD-BBQ-02	主厨秘制生拌牛肉配无菌鲜蛋	主厨特选	选用每日冷链直达黄牛肉后腿肉芯，搭配日本可生食认证兰皇蛋与手熬梨汁。	["每日鲜送无冷冻","日本兰皇无菌蛋","清甜手榨雪梨汁调味"]	58.00	份	\N	ACTIVE	2026-11-04 08:49:23.049856+00	2026-11-04 08:49:23.049856+00
\.


--
-- Data for Name: service; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.service (id, tenant_id, merchant_id, brand_id, service_code, name, category, duration, description, selling_points, standard_price, booking_notice, image_url, status, created_at, updated_at) FROM stdin;
1	tenant_default	2	2	SVC-EDU-01	青少儿 Python & AI 人工智能 1对1 线下试听体验课	试听体验	90	包含90分钟名师启发式互动体验，现场亲手编写并运行第一个智能对话小助手。	["清北名师双师授课","零基础亲手打造AI小游戏","赠送少儿逻辑思维专业评估报告"]	299.00	需提前至少24小时预约，每位学员限体验一次	\N	ACTIVE	2026-11-04 08:49:23.051694+00	2026-11-04 08:49:23.051694+00
\.


--
-- Data for Name: store; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.store (id, tenant_id, merchant_id, store_name, city, address, contact_phone, created_at, brand_id, store_code, store_type, country_code, district, longitude, latitude, timezone, contact_manager, business_hours, special_hours_note, status, updated_at, is_deleted) FROM stdin;
1	tenant_default	1	鹿鸣炭火烤肉 (高新万达旗舰店)	西安市	高新万达广场4楼	029-88889999	2026-11-04 05:45:51.497341+00	\N	STR-001	DIRECT	CN	雁塔区	108.887212	34.221568	Asia/Shanghai	张店长	{"openTime":"10:00","closeTime":"22:00","days":["1","2","3","4","5","6","7"]}	\N	OPENING	2026-11-04 08:11:43.750865+00	0
2	tenant_default	2	星辰少儿编程 (中关村旗舰校区)	北京市	中关村南大街1号数码大厦A座3层	010-88886666	2026-11-04 08:20:36.655073+00	2	STR-9BC43E52	DIRECT	CN	海淀区	116.321456	39.967812	Asia/Shanghai	李校长	{"openTime":"10:00","closeTime":"22:00","days":["1","2","3","4","5","6","7"]}	周末及寒暑假全天开放体验课程	OPENING	2026-11-04 08:20:36.655073+00	0
\.


--
-- Data for Name: store_product; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.store_product (id, tenant_id, store_id, product_id, price, original_price, stock_status, status, valid_from, valid_to, created_at, updated_at) FROM stdin;
1	tenant_default	1	1	49.90	68.00	IN_STOCK	ON_SALE	\N	\N	2026-11-04 08:49:23.053252+00	2026-11-04 08:49:23.053252+00
2	tenant_default	1	2	52.00	58.00	IN_STOCK	ON_SALE	\N	\N	2026-11-04 08:49:23.053252+00	2026-11-04 08:49:23.053252+00
\.


--
-- Data for Name: store_service; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.store_service (id, tenant_id, store_id, service_id, price, original_price, booking_rule, status, valid_from, valid_to, created_at, updated_at) FROM stdin;
1	tenant_default	2	1	9.90	299.00	周末及节假日需提前2天预约排期	ON_SALE	\N	\N	2026-11-04 08:49:23.054687+00	2026-11-04 08:49:23.054687+00
\.


--
-- Data for Name: sys_tenant; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.sys_tenant (id, name, plan_tier, status, created_at, updated_at) FROM stdin;
tenant_default	西贝爱尚餐饮连锁 (旗舰体验空间)	PRO	ACTIVE	2026-11-04 05:45:51.493285+00	2026-11-04 05:45:51.493285+00
\.


--
-- Data for Name: sys_user; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.sys_user (id, tenant_id, username, phone, password_hash, role, status, created_at, updated_at) FROM stdin;
1	tenant_default	张店长	13800000000	\N	MERCHANT_ADMIN	ACTIVE	2026-11-04 05:45:51.498854+00	2026-11-04 05:45:51.498854+00
\.


--
-- Data for Name: vd_render_task; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.vd_render_task (id, tenant_id, project_id, output_url, progress, status, error_message, created_at, updated_at) FROM stdin;
\.


--
-- Data for Name: vd_video_project; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.vd_video_project (id, tenant_id, script_id, title, aspect_ratio, status, created_at) FROM stdin;
\.


--
-- Data for Name: viral_video_case; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.viral_video_case (id, industry_code, case_code, title, platform, video_type, views_count, conversion_rate, hook_script, body_script, cta_script, key_takeaways, tags, created_at) FROM stdin;
1	FOOD_BEVERAGE	CASE-BBQ-01	【穷鬼挑战】万达人均40吃现切炭烤鲜肉，老板惊呼快别拍了！	DOUYIN	PRICE_CHALLENGE	238.4w	38.2%	“别再吃外卖料理包了！今天花一份快餐的钱，带你们在核心商圈万达吃顿现切炭火鲜肉！”	镜头快速推到明档后厨，师傅手起刀落切下一片大理石纹理安格斯牛五花，炭火慢烤滋滋冒油，蘸上秘制鲜熬果酱。门市原价¥68，本店专享只要¥49.9！	“点击左下角一键领券，到店消费满200再立减40，限量剩余142份手慢无，赶紧带你的饭搭子冲！”	核心爆款逻辑：穷鬼挑战形成巨大反差，高密度食欲特写打消品质顾虑，真实门店定位和秒杀券直接促成同城核销。	["同城探店", "穷鬼套餐", "炭火鲜肉", "高转化"]	2026-11-04 13:41:39.81663+00
2	FOOD_BEVERAGE	CASE-BBQ-02	【反常识探店】为什么这家烤肉店从不推荐招牌肥牛？只因隐藏吃法更炸裂！	RED	IN_STORE_EXPERIENCE	152.0w	31.5%	“90%来这家店的人都点错了！老饕才知道的隐藏神仙吃法是……”	主厨亲自出镜调配秘制生拌牛肉配无菌鲜蛋，蛋黄戳破缓缓包裹原切牛肉，入口清甜丝滑，搭配万达露台绝美情侣景观位。	“现在点击主页一键预约万达景观包厢，免排队再免费送主厨手熬鲜果柠檬茶2杯！”	核心爆款逻辑：小红书用户极度喜爱老饕隐藏吃法，高颜值摆盘出片，结合情侣约会场景精准收割白领客群。	["情侣探店", "隐藏菜单", "氛围感餐厅", "同城必吃"]	2026-11-04 13:41:39.81663+00
3	TEEN_EDUCATION	CASE-EDU-01	【育儿救星】把孩子玩手机的瘾，变成写代码造游戏的超能力！	CHANNELS	TUTORIAL	88.6w	42.0%	“别再每天为了玩手机跟孩子大吼大叫了！看这套名师方法，孩子自己动手做出了可交互游戏！”	展示9岁孩子在清北双师指导下，用拖拽图形化算法搭建出自己的AI迷宫探险游戏，孩子两眼放光主动讲解逻辑循环结构。	“点击视频下方预约中关村旗舰校区1对1名师试听课，原价299限时9.9元秒杀，限额前50名！”	核心爆款逻辑：击中视频号中年父母对手机依赖与沉迷游戏的痛点，以成果展示激发家长自豪感，9.9元极低门槛引流。	["育儿痛点", "少儿编程", "名师试听", "逻辑培养"]	2026-11-04 13:41:39.81663+00
4	BEAUTY_SALON	CASE-BEAUTY-01	【黄黑皮逆袭】高级显白美甲配色指南，手黑妹子闭眼冲！	RED	PRODUCT_SELLING	180.3w	29.8%	“黄黑皮女生做美甲千万避开荧光色！这三款高定显白焦糖琥珀，做完显手白两个度！”	微距拍摄美甲师一笔勾勒晕染琥珀纹理，特写灯光下指尖晶莹剔透，对比刚进店时的暗沉手部，视觉冲击拉满。	“同城小姐姐点击左下角预约，本周立享初次到店专属7折，附赠手部精油深层SPA护理！”	核心爆款逻辑：垂直痛点击中女性爱美焦虑，色板实用性强引发收藏与到店预约。	["美甲显白", "小红书爆款", "到店特惠", "审美救赎"]	2026-11-04 13:41:39.81663+00
5	FOOD_BEVERAGE	CASE-BBQ-01	【穷鬼挑战】万达人均40吃现切炭烤鲜肉，老板惊呼快别拍了！	DOUYIN	PRICE_CHALLENGE	238.4w	38.2%	“别再吃外卖料理包了！今天花一份快餐的钱，带你们在核心商圈万达吃顿现切炭火鲜肉！”	镜头快速推到明档后厨，师傅手起刀落切下一片大理石纹理安格斯牛五花，炭火慢烤滋滋冒油，蘸上秘制鲜熬果酱。门市原价¥68，本店专享只要¥49.9！	“点击左下角一键领券，到店消费满200再立减40，限量剩余142份手慢无，赶紧带你的饭搭子冲！”	核心爆款逻辑：穷鬼挑战形成巨大反差，高密度食欲特写打消品质顾虑，真实门店定位和秒杀券直接促成同城核销。	["同城探店", "穷鬼套餐", "炭火鲜肉", "高转化"]	2026-11-04 13:43:24.967699+00
6	FOOD_BEVERAGE	CASE-BBQ-02	【反常识探店】为什么这家烤肉店从不推荐招牌肥牛？只因隐藏吃法更炸裂！	RED	IN_STORE_EXPERIENCE	152.0w	31.5%	“90%来这家店的人都点错了！老饕才知道的隐藏神仙吃法是……”	主厨亲自出镜调配秘制生拌牛肉配无菌鲜蛋，蛋黄戳破缓缓包裹原切牛肉，入口清甜丝滑，搭配万达露台绝美情侣景观位。	“现在点击主页一键预约万达景观包厢，免排队再免费送主厨手熬鲜果柠檬茶2杯！”	核心爆款逻辑：小红书用户极度喜爱老饕隐藏吃法，高颜值摆盘出片，结合情侣约会场景精准收割白领客群。	["情侣探店", "隐藏菜单", "氛围感餐厅", "同城必吃"]	2026-11-04 13:43:24.967699+00
7	TEEN_EDUCATION	CASE-EDU-01	【育儿救星】把孩子玩手机的瘾，变成写代码造游戏的超能力！	CHANNELS	TUTORIAL	88.6w	42.0%	“别再每天为了玩手机跟孩子大吼大叫了！看这套名师方法，孩子自己动手做出了可交互游戏！”	展示9岁孩子在清北双师指导下，用拖拽图形化算法搭建出自己的AI迷宫探险游戏，孩子两眼放光主动讲解逻辑循环结构。	“点击视频下方预约中关村旗舰校区1对1名师试听课，原价299限时9.9元秒杀，限额前50名！”	核心爆款逻辑：击中视频号中年父母对手机依赖与沉迷游戏的痛点，以成果展示激发家长自豪感，9.9元极低门槛引流。	["育儿痛点", "少儿编程", "名师试听", "逻辑培养"]	2026-11-04 13:43:24.967699+00
8	BEAUTY_SALON	CASE-BEAUTY-01	【黄黑皮逆袭】高级显白美甲配色指南，手黑妹子闭眼冲！	RED	PRODUCT_SELLING	180.3w	29.8%	“黄黑皮女生做美甲千万避开荧光色！这三款高定显白焦糖琥珀，做完显手白两个度！”	微距拍摄美甲师一笔勾勒晕染琥珀纹理，特写灯光下指尖晶莹剔透，对比刚进店时的暗沉手部，视觉冲击拉满。	“同城小姐姐点击左下角预约，本周立享初次到店专属7折，附赠手部精油深层SPA护理！”	核心爆款逻辑：垂直痛点击中女性爱美焦虑，色板实用性强引发收藏与到店预约。	["美甲显白", "小红书爆款", "到店特惠", "审美救赎"]	2026-11-04 13:43:24.967699+00
\.


--
-- Name: ai_context_source_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.ai_context_source_id_seq', 6, true);


--
-- Name: audience_profile_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.audience_profile_id_seq', 2, true);


--
-- Name: billing_subscription_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.billing_subscription_id_seq', 1, false);


--
-- Name: brand_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.brand_id_seq', 2, true);


--
-- Name: campaign_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.campaign_id_seq', 2, true);


--
-- Name: crm_customer_lead_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.crm_customer_lead_id_seq', 1, false);


--
-- Name: ct_script_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.ct_script_id_seq', 1, false);


--
-- Name: ct_script_scene_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.ct_script_scene_id_seq', 1, false);


--
-- Name: ct_topic_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.ct_topic_id_seq', 1, false);


--
-- Name: knowledge_base_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.knowledge_base_id_seq', 1, false);


--
-- Name: knowledge_chunk_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.knowledge_chunk_id_seq', 3, true);


--
-- Name: knowledge_document_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.knowledge_document_id_seq', 2, true);


--
-- Name: knowledge_industry_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.knowledge_industry_id_seq', 10, true);


--
-- Name: marketing_speech_hook_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.marketing_speech_hook_id_seq', 16, true);


--
-- Name: merchant_audit_log_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.merchant_audit_log_id_seq', 3, true);


--
-- Name: merchant_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.merchant_id_seq', 2, true);


--
-- Name: pb_platform_account_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.pb_platform_account_id_seq', 1, false);


--
-- Name: pb_publish_task_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.pb_publish_task_id_seq', 1, false);


--
-- Name: product_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.product_id_seq', 2, true);


--
-- Name: service_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.service_id_seq', 1, true);


--
-- Name: store_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.store_id_seq', 2, true);


--
-- Name: store_product_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.store_product_id_seq', 2, true);


--
-- Name: store_service_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.store_service_id_seq', 1, true);


--
-- Name: sys_user_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.sys_user_id_seq', 1, true);


--
-- Name: viral_video_case_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.viral_video_case_id_seq', 8, true);


--
-- Name: ai_context_source ai_context_source_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ai_context_source
    ADD CONSTRAINT ai_context_source_pkey PRIMARY KEY (id);


--
-- Name: audience_profile audience_profile_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.audience_profile
    ADD CONSTRAINT audience_profile_pkey PRIMARY KEY (id);


--
-- Name: billing_subscription billing_subscription_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.billing_subscription
    ADD CONSTRAINT billing_subscription_pkey PRIMARY KEY (id);


--
-- Name: billing_subscription billing_subscription_tenant_id_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.billing_subscription
    ADD CONSTRAINT billing_subscription_tenant_id_key UNIQUE (tenant_id);


--
-- Name: brand brand_brand_code_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.brand
    ADD CONSTRAINT brand_brand_code_key UNIQUE (brand_code);


--
-- Name: brand brand_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.brand
    ADD CONSTRAINT brand_pkey PRIMARY KEY (id);


--
-- Name: campaign campaign_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.campaign
    ADD CONSTRAINT campaign_pkey PRIMARY KEY (id);


--
-- Name: crm_customer_lead crm_customer_lead_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.crm_customer_lead
    ADD CONSTRAINT crm_customer_lead_pkey PRIMARY KEY (id);


--
-- Name: ct_script ct_script_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ct_script
    ADD CONSTRAINT ct_script_pkey PRIMARY KEY (id);


--
-- Name: ct_script_scene ct_script_scene_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ct_script_scene
    ADD CONSTRAINT ct_script_scene_pkey PRIMARY KEY (id);


--
-- Name: ct_topic ct_topic_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ct_topic
    ADD CONSTRAINT ct_topic_pkey PRIMARY KEY (id);


--
-- Name: knowledge_base knowledge_base_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_base
    ADD CONSTRAINT knowledge_base_pkey PRIMARY KEY (id);


--
-- Name: knowledge_chunk knowledge_chunk_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_chunk
    ADD CONSTRAINT knowledge_chunk_pkey PRIMARY KEY (id);


--
-- Name: knowledge_document knowledge_document_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_document
    ADD CONSTRAINT knowledge_document_pkey PRIMARY KEY (id);


--
-- Name: knowledge_industry knowledge_industry_industry_code_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_industry
    ADD CONSTRAINT knowledge_industry_industry_code_key UNIQUE (industry_code);


--
-- Name: knowledge_industry knowledge_industry_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_industry
    ADD CONSTRAINT knowledge_industry_pkey PRIMARY KEY (id);


--
-- Name: marketing_speech_hook marketing_speech_hook_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.marketing_speech_hook
    ADD CONSTRAINT marketing_speech_hook_pkey PRIMARY KEY (id);


--
-- Name: md_media_asset md_media_asset_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.md_media_asset
    ADD CONSTRAINT md_media_asset_pkey PRIMARY KEY (id);


--
-- Name: merchant_audit_log merchant_audit_log_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.merchant_audit_log
    ADD CONSTRAINT merchant_audit_log_pkey PRIMARY KEY (id);


--
-- Name: merchant merchant_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.merchant
    ADD CONSTRAINT merchant_pkey PRIMARY KEY (id);


--
-- Name: pb_platform_account pb_platform_account_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pb_platform_account
    ADD CONSTRAINT pb_platform_account_pkey PRIMARY KEY (id);


--
-- Name: pb_publish_task pb_publish_task_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pb_publish_task
    ADD CONSTRAINT pb_publish_task_pkey PRIMARY KEY (id);


--
-- Name: product product_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.product
    ADD CONSTRAINT product_pkey PRIMARY KEY (id);


--
-- Name: service service_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.service
    ADD CONSTRAINT service_pkey PRIMARY KEY (id);


--
-- Name: store store_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.store
    ADD CONSTRAINT store_pkey PRIMARY KEY (id);


--
-- Name: store_product store_product_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.store_product
    ADD CONSTRAINT store_product_pkey PRIMARY KEY (id);


--
-- Name: store_service store_service_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.store_service
    ADD CONSTRAINT store_service_pkey PRIMARY KEY (id);


--
-- Name: sys_tenant sys_tenant_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sys_tenant
    ADD CONSTRAINT sys_tenant_pkey PRIMARY KEY (id);


--
-- Name: sys_user sys_user_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sys_user
    ADD CONSTRAINT sys_user_pkey PRIMARY KEY (id);


--
-- Name: vd_render_task vd_render_task_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vd_render_task
    ADD CONSTRAINT vd_render_task_pkey PRIMARY KEY (id);


--
-- Name: vd_video_project vd_video_project_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vd_video_project
    ADD CONSTRAINT vd_video_project_pkey PRIMARY KEY (id);


--
-- Name: viral_video_case viral_video_case_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.viral_video_case
    ADD CONSTRAINT viral_video_case_pkey PRIMARY KEY (id);


--
-- Name: idx_ai_ctx_fact_level; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_ai_ctx_fact_level ON public.ai_context_source USING btree (fact_level);


--
-- Name: idx_ai_ctx_tenant_mch; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_ai_ctx_tenant_mch ON public.ai_context_source USING btree (tenant_id, merchant_id, is_active);


--
-- Name: idx_ai_ctx_type; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_ai_ctx_type ON public.ai_context_source USING btree (source_type);


--
-- Name: idx_audience_tenant_merchant; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_audience_tenant_merchant ON public.audience_profile USING btree (tenant_id, merchant_id, brand_id);


--
-- Name: idx_brand_tenant; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_brand_tenant ON public.brand USING btree (tenant_id, merchant_id);


--
-- Name: idx_campaign_time_guard; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_campaign_time_guard ON public.campaign USING btree (tenant_id, merchant_id, status, start_at, end_at);


--
-- Name: idx_case_industry; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_case_industry ON public.viral_video_case USING btree (industry_code);


--
-- Name: idx_chunk_doc; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_chunk_doc ON public.knowledge_chunk USING btree (doc_id);


--
-- Name: idx_chunk_embedding; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_chunk_embedding ON public.knowledge_chunk USING hnsw (embedding public.vector_cosine_ops);


--
-- Name: idx_chunk_industry; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_chunk_industry ON public.knowledge_chunk USING btree (industry_code);


--
-- Name: idx_chunk_tenant; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_chunk_tenant ON public.knowledge_chunk USING btree (tenant_id);


--
-- Name: idx_ind_code; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_ind_code ON public.knowledge_industry USING btree (industry_code);


--
-- Name: idx_kdoc_industry; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_kdoc_industry ON public.knowledge_document USING btree (industry_code);


--
-- Name: idx_kdoc_tenant_mch; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_kdoc_tenant_mch ON public.knowledge_document USING btree (tenant_id, merchant_id);


--
-- Name: idx_mch_audit_log; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_mch_audit_log ON public.merchant_audit_log USING btree (tenant_id, merchant_id);


--
-- Name: idx_product_merchant_brand; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_product_merchant_brand ON public.product USING btree (tenant_id, merchant_id, brand_id);


--
-- Name: idx_service_merchant_brand; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_service_merchant_brand ON public.service USING btree (tenant_id, merchant_id, brand_id);


--
-- Name: idx_speech_industry; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_speech_industry ON public.marketing_speech_hook USING btree (industry_code);


--
-- Name: idx_speech_scene; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX idx_speech_scene ON public.marketing_speech_hook USING btree (scene_type);


--
-- Name: uk_campaign_tenant_code; Type: INDEX; Schema: public; Owner: postgres
--

CREATE UNIQUE INDEX uk_campaign_tenant_code ON public.campaign USING btree (tenant_id, campaign_code);


--
-- Name: uk_product_tenant_code; Type: INDEX; Schema: public; Owner: postgres
--

CREATE UNIQUE INDEX uk_product_tenant_code ON public.product USING btree (tenant_id, product_code);


--
-- Name: uk_service_tenant_code; Type: INDEX; Schema: public; Owner: postgres
--

CREATE UNIQUE INDEX uk_service_tenant_code ON public.service USING btree (tenant_id, service_code);


--
-- Name: uk_store_product_unique; Type: INDEX; Schema: public; Owner: postgres
--

CREATE UNIQUE INDEX uk_store_product_unique ON public.store_product USING btree (tenant_id, store_id, product_id);


--
-- Name: uk_store_service_unique; Type: INDEX; Schema: public; Owner: postgres
--

CREATE UNIQUE INDEX uk_store_service_unique ON public.store_service USING btree (tenant_id, store_id, service_id);


--
-- Name: ai_context_source ai_context_source_merchant_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ai_context_source
    ADD CONSTRAINT ai_context_source_merchant_id_fkey FOREIGN KEY (merchant_id) REFERENCES public.merchant(id) ON DELETE CASCADE;


--
-- Name: brand brand_merchant_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.brand
    ADD CONSTRAINT brand_merchant_id_fkey FOREIGN KEY (merchant_id) REFERENCES public.merchant(id);


--
-- Name: brand brand_tenant_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.brand
    ADD CONSTRAINT brand_tenant_id_fkey FOREIGN KEY (tenant_id) REFERENCES public.sys_tenant(id);


--
-- Name: ct_script_scene ct_script_scene_script_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ct_script_scene
    ADD CONSTRAINT ct_script_scene_script_id_fkey FOREIGN KEY (script_id) REFERENCES public.ct_script(id) ON DELETE CASCADE;


--
-- Name: ct_script ct_script_topic_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.ct_script
    ADD CONSTRAINT ct_script_topic_id_fkey FOREIGN KEY (topic_id) REFERENCES public.ct_topic(id);


--
-- Name: knowledge_chunk knowledge_chunk_doc_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_chunk
    ADD CONSTRAINT knowledge_chunk_doc_id_fkey FOREIGN KEY (doc_id) REFERENCES public.knowledge_document(id) ON DELETE CASCADE;


--
-- Name: knowledge_document knowledge_document_industry_code_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.knowledge_document
    ADD CONSTRAINT knowledge_document_industry_code_fkey FOREIGN KEY (industry_code) REFERENCES public.knowledge_industry(industry_code) ON DELETE CASCADE;


--
-- Name: marketing_speech_hook marketing_speech_hook_industry_code_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.marketing_speech_hook
    ADD CONSTRAINT marketing_speech_hook_industry_code_fkey FOREIGN KEY (industry_code) REFERENCES public.knowledge_industry(industry_code) ON DELETE CASCADE;


--
-- Name: merchant merchant_tenant_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.merchant
    ADD CONSTRAINT merchant_tenant_id_fkey FOREIGN KEY (tenant_id) REFERENCES public.sys_tenant(id);


--
-- Name: pb_publish_task pb_publish_task_render_task_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pb_publish_task
    ADD CONSTRAINT pb_publish_task_render_task_id_fkey FOREIGN KEY (render_task_id) REFERENCES public.vd_render_task(id);


--
-- Name: store store_merchant_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.store
    ADD CONSTRAINT store_merchant_id_fkey FOREIGN KEY (merchant_id) REFERENCES public.merchant(id);


--
-- Name: sys_user sys_user_tenant_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.sys_user
    ADD CONSTRAINT sys_user_tenant_id_fkey FOREIGN KEY (tenant_id) REFERENCES public.sys_tenant(id);


--
-- Name: vd_render_task vd_render_task_project_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vd_render_task
    ADD CONSTRAINT vd_render_task_project_id_fkey FOREIGN KEY (project_id) REFERENCES public.vd_video_project(id);


--
-- Name: vd_video_project vd_video_project_script_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vd_video_project
    ADD CONSTRAINT vd_video_project_script_id_fkey FOREIGN KEY (script_id) REFERENCES public.ct_script(id);


--
-- Name: viral_video_case viral_video_case_industry_code_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.viral_video_case
    ADD CONSTRAINT viral_video_case_industry_code_fkey FOREIGN KEY (industry_code) REFERENCES public.knowledge_industry(industry_code) ON DELETE CASCADE;


--
-- PostgreSQL database dump complete
--

\unrestrict loglL0dznru0zRRSNtcGqGXYhGxex5UafmoB7ljNijTnLN1lfdCgh9LtRbYGHBw

