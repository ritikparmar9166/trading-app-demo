DELETE FROM stock_price;

INSERT INTO stock_price (stock_symbol, price, last_updated) VALUES
('RELIANCE', 2500.00, NOW()),
('TCS', 3500.00, NOW()),
('INFY', 1500.00, NOW()),
('HDFCBANK', 1600.00, NOW()),
('ICICIBANK', 950.00, NOW()),
('SBIN', 600.00, NOW()),
('HINDUNILVR', 2400.00, NOW()),
('BAJFINANCE', 7200.00, NOW()),
('ASIANPAINT', 3100.00, NOW()),
('ITC', 500.00, NOW());