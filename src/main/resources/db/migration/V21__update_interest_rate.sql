ALTER TABLE liability ADD COLUMN interest_rate NUMERIC(7, 2);

ALTER TABLE bank_accounts ALTER COLUMN interest_rate TYPE NUMERIC(7, 2);

ALTER TABLE savings ALTER COLUMN interest_rate TYPE NUMERIC(7, 2);

ALTER TABLE investments ALTER COLUMN interest_rate TYPE NUMERIC(7, 2);