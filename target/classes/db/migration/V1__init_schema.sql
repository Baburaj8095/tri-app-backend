CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE IF NOT EXISTS tri_app_users (
  id UUID PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  email VARCHAR(160) UNIQUE,
  phone VARCHAR(40) UNIQUE,
  role VARCHAR(30) NOT NULL DEFAULT 'USER',
  permissions VARCHAR(500),
  created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS tri_app_otp_challenges (
  id UUID PRIMARY KEY,
  purpose VARCHAR(20) NOT NULL,
  channel VARCHAR(20) NOT NULL,
  destination VARCHAR(160) NOT NULL,
  name VARCHAR(120),
  otp_hash VARCHAR(120) NOT NULL,
  expires_at TIMESTAMP NOT NULL,
  attempts INT NOT NULL DEFAULT 0,
  max_attempts INT NOT NULL DEFAULT 5,
  throttled_until TIMESTAMP NULL,
  consumed_at TIMESTAMP NULL,
  created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS tri_app_categories (
  id UUID PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  icon_url VARCHAR(300),
  sort_order INT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS tri_app_products (
  id UUID PRIMARY KEY,
  title VARCHAR(180) NOT NULL,
  description TEXT,
  image_url VARCHAR(300),
  price NUMERIC(10,2) NOT NULL,
  mrp NUMERIC(10,2) NOT NULL,
  category_id UUID REFERENCES tri_app_categories(id),
  rating NUMERIC(2,1),
  active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS tri_app_banners (
  id UUID PRIMARY KEY,
  image_url VARCHAR(300) NOT NULL,
  deeplink VARCHAR(300),
  sort_order INT NOT NULL DEFAULT 0,
  active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS tri_app_deals (
  id UUID PRIMARY KEY,
  product_id UUID REFERENCES tri_app_products(id),
  off_pct INT NOT NULL,
  tag VARCHAR(120),
  starts_at TIMESTAMP NOT NULL,
  ends_at TIMESTAMP NOT NULL,
  active BOOLEAN NOT NULL DEFAULT TRUE
);