CREATE TABLE prices (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    symbol     VARCHAR(10)    NOT NULL,
    price      NUMERIC(12, 2) NOT NULL,
    created_at TIMESTAMPTZ    NOT NULL
);

CREATE INDEX idx_prices_symbol_time ON prices (symbol, created_at DESC);
