UPDATE real_estate
SET number_bedrooms = 0
WHERE number_bedrooms IS NULL;

UPDATE real_estate
SET number_bathrooms = 0
WHERE number_bathrooms IS NULL;

ALTER TABLE real_estate
    ALTER COLUMN number_bedrooms SET NOT NULL,
ALTER COLUMN number_bathrooms SET NOT NULL;



ALTER TABLE assets
    ADD COLUMN location VARCHAR(255);

ALTER TABLE assets
ALTER COLUMN description TYPE TEXT;



ALTER TABLE furniture
    ADD COLUMN color VARCHAR(255);

ALTER TABLE furniture
    ADD COLUMN quantity INTEGER;

UPDATE furniture
SET quantity = 1
WHERE quantity IS NULL;

ALTER TABLE furniture
    ALTER COLUMN quantity SET NOT NULL;



ALTER TABLE miscellaneous
DROP COLUMN description;

ALTER TABLE miscellaneous
    ADD COLUMN color VARCHAR(255);


ALTER TABLE assets_valution_history
    RENAME TO assets_valuation_history;

ALTER TABLE assets_valuation_history
ALTER COLUMN value TYPE NUMERIC(19, 2);

ALTER TABLE assets_valuation_history
    ALTER COLUMN value SET NOT NULL;

ALTER TABLE assets_valuation_history
    ADD COLUMN currency VARCHAR(3);

UPDATE assets_valuation_history avh
SET currency = a.currency
    FROM assets a
WHERE avh.asset_id = a.id;

ALTER TABLE assets_valuation_history
    ALTER COLUMN currency SET NOT NULL;


DROP TABLE asset_value_history;


ALTER TABLE liability_collateral
    ALTER COLUMN name SET NOT NULL;



ALTER TABLE liability_payment_schedule
    RENAME COLUMN installment_amount TO instalment_amount;

ALTER TABLE liability_payment_schedule
    RENAME COLUMN installment_due_date TO instalment_due_date;


ALTER TABLE liability_payment
    ALTER COLUMN payment_schedule_id DROP NOT NULL;

ALTER TABLE liability_payment
DROP COLUMN description;



ALTER TABLE liability
    ADD COLUMN description TEXT;