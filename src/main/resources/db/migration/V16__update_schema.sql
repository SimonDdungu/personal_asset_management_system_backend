CREATE TABLE asset_value_history (
         id UUID PRIMARY KEY,
         asset_id UUID NOT NULL,
         value NUMERIC(19, 2) NOT NULL,
         currency VARCHAR(3) NOT NULL,
         recorded_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

         CONSTRAINT fk_asset_value_history_asset FOREIGN KEY (asset_id) REFERENCES assets(id) ON DELETE CASCADE
);

-- Create liability collateral table
CREATE TABLE liability_collateral (
          id UUID PRIMARY KEY,
          liability_id UUID NOT NULL,
          name VARCHAR(255),
          description TEXT,
          currency VARCHAR(3) NOT NULL,
          estimated_value NUMERIC(19, 2) NOT NULL,
          created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
          updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

          CONSTRAINT fk_liability_collateral_liability FOREIGN KEY (liability_id) REFERENCES liability(id) ON DELETE CASCADE
);

-- Create liability payment schedule table
CREATE TABLE liability_payment_schedule (
        id UUID PRIMARY KEY,
        liability_id UUID NOT NULL,
        installment_amount NUMERIC(19, 2) NOT NULL,
        installment_due_date DATE NOT NULL,
        frequency VARCHAR(255) NOT NULL,
        is_active BOOLEAN NOT NULL,
        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
        updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

        CONSTRAINT fk_liability_payment_schedule_liability FOREIGN KEY (liability_id) REFERENCES liability(id) ON DELETE CASCADE
);

-- Create liability payment table
CREATE TABLE liability_payment (
       id UUID PRIMARY KEY,
       liability_id UUID NOT NULL,
       payment_schedule_id UUID NOT NULL,
       amount_paid NUMERIC(19, 2) NOT NULL,
       payment_date DATE NOT NULL,
       reference VARCHAR(255),
       description TEXT,
       created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

       CONSTRAINT fk_liability_payment_liability FOREIGN KEY (liability_id) REFERENCES liability(id) ON DELETE CASCADE,

       CONSTRAINT fk_liability_payment_schedule FOREIGN KEY (payment_schedule_id) REFERENCES liability_payment_schedule(id) ON DELETE CASCADE
);

-- Indexes
CREATE INDEX idx_liability_collateral_liability_id
    ON liability_collateral(liability_id);

CREATE INDEX idx_liability_payment_liability_id
    ON liability_payment(liability_id);

CREATE INDEX idx_liability_payment_schedule_id
    ON liability_payment(payment_schedule_id);

CREATE INDEX idx_liability_payment_schedule_liability_id
    ON liability_payment_schedule(liability_id);

CREATE INDEX idx_asset_value_history_recorded_at ON asset_value_history(asset_id, recorded_at DESC);

-- Remove asset_type from assets
ALTER TABLE assets DROP COLUMN asset_type;

-- Remove previous_balance from bank_accounts
ALTER TABLE bank_accounts DROP COLUMN previous_balance;

-- Remove retired loan and per-entity description columns
DROP TABLE loans;
ALTER TABLE land DROP COLUMN description;
ALTER TABLE furniture DROP COLUMN description;

-- Migrate liabilities from asset-linked records to user-owned financial records
ALTER TABLE liability
    ADD COLUMN user_id UUID,
    ADD COLUMN category VARCHAR(255),
    ADD COLUMN currency VARCHAR(3),
    ADD COLUMN original_amount NUMERIC(19, 2),
    ADD COLUMN outstanding_amount NUMERIC(19, 2),
    ADD COLUMN outstanding_amount_updated_at TIMESTAMP WITH TIME ZONE,
    ADD COLUMN is_secured BOOLEAN,
    ADD COLUMN start_date DATE,
    ADD COLUMN maturity_date DATE;

UPDATE liability l
SET user_id = a.user_id,
    category = 'OTHER',
    currency = a.currency,
    original_amount = a.current_value,
    outstanding_amount = a.current_value,
    outstanding_amount_updated_at = CURRENT_TIMESTAMP,
    is_secured = FALSE
FROM assets a
WHERE l.asset_id = a.id;

ALTER TABLE liability
    ALTER COLUMN user_id SET NOT NULL,
    ALTER COLUMN category SET NOT NULL,
    ALTER COLUMN currency SET NOT NULL,
    ALTER COLUMN original_amount SET NOT NULL,
    ALTER COLUMN outstanding_amount SET NOT NULL,
    ALTER COLUMN outstanding_amount_updated_at SET NOT NULL,
    ALTER COLUMN is_secured SET NOT NULL;

ALTER TABLE liability
    ADD CONSTRAINT fk_liability_user FOREIGN KEY (user_id) REFERENCES users(id);

ALTER TABLE liability
    DROP COLUMN asset_id,
    DROP COLUMN due_date,
    DROP COLUMN description;
