CREATE TABLE liability_valuation_history (
     id UUID PRIMARY KEY,
     liability_id UUID NOT NULL REFERENCES liability(id),
     outstanding_amount NUMERIC(19,2) NOT NULL,
     currency VARCHAR(3) NOT NULL,
     recorded_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_liability_valuation_history_liability_date
    ON liability_valuation_history (liability_id, recorded_at);