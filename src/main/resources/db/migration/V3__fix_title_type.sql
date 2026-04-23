ALTER TABLE tri_app_products
  ALTER COLUMN title TYPE VARCHAR(180)
  USING title::text;