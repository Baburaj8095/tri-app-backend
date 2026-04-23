-- Manual maintenance script for Flyway history in remote DBs.
-- Use ONLY if migrations are stuck due to previous failed runs.
-- This is not executed automatically by Flyway.

-- Remove specific failed versions
DELETE FROM flyway_schema_history WHERE version IN ('1','2');

-- Or, if safe for this app, reset Flyway history entirely
-- TRUNCATE TABLE flyway_schema_history;