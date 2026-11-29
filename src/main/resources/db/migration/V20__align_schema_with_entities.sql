ALTER TABLE assets DROP COLUMN IF EXISTS asset_type;
ALTER TABLE bank_accounts DROP COLUMN IF EXISTS previous_balance;
ALTER TABLE land DROP COLUMN IF EXISTS description;
ALTER TABLE furniture DROP COLUMN IF EXISTS description;
DROP TABLE IF EXISTS loans;

ALTER TABLE liability
    ADD COLUMN IF NOT EXISTS user_id UUID,
    ADD COLUMN IF NOT EXISTS category VARCHAR(255),
    ADD COLUMN IF NOT EXISTS currency VARCHAR(3),
    ADD COLUMN IF NOT EXISTS original_amount NUMERIC(19, 2),
    ADD COLUMN IF NOT EXISTS outstanding_amount NUMERIC(19, 2),
    ADD COLUMN IF NOT EXISTS outstanding_amount_updated_at TIMESTAMP WITH TIME ZONE,
    ADD COLUMN IF NOT EXISTS is_secured BOOLEAN,
    ADD COLUMN IF NOT EXISTS start_date DATE,
    ADD COLUMN IF NOT EXISTS maturity_date DATE;

DO $$
BEGIN
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_schema = current_schema()
          AND table_name = 'liability'
          AND column_name = 'asset_id'
    ) THEN
        UPDATE liability l
        SET user_id = COALESCE(l.user_id, a.user_id),
            category = COALESCE(l.category, 'OTHER'),
            currency = COALESCE(l.currency, a.currency),
            original_amount = COALESCE(l.original_amount, a.current_value),
            outstanding_amount = COALESCE(l.outstanding_amount, a.current_value),
            outstanding_amount_updated_at = COALESCE(l.outstanding_amount_updated_at, CURRENT_TIMESTAMP),
            is_secured = COALESCE(l.is_secured, FALSE)
        FROM assets a
        WHERE l.asset_id = a.id;
    END IF;
END
$$;

UPDATE liability
SET category = COALESCE(category, 'OTHER'),
    currency = COALESCE(currency, 'USD'),
    original_amount = COALESCE(original_amount, 0),
    outstanding_amount = COALESCE(outstanding_amount, 0),
    outstanding_amount_updated_at = COALESCE(outstanding_amount_updated_at, CURRENT_TIMESTAMP),
    is_secured = COALESCE(is_secured, FALSE);

ALTER TABLE liability
    ALTER COLUMN category SET NOT NULL,
    ALTER COLUMN currency SET NOT NULL,
    ALTER COLUMN original_amount SET NOT NULL,
    ALTER COLUMN outstanding_amount SET NOT NULL,
    ALTER COLUMN outstanding_amount_updated_at SET NOT NULL,
    ALTER COLUMN is_secured SET NOT NULL;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM pg_constraint WHERE conname = 'fk_liability_user'
    ) THEN
        ALTER TABLE liability
            ADD CONSTRAINT fk_liability_user FOREIGN KEY (user_id) REFERENCES users(id);
    END IF;
END
$$;

ALTER TABLE liability
    DROP COLUMN IF EXISTS asset_id,
    DROP COLUMN IF EXISTS due_date,
    DROP COLUMN IF EXISTS description;
