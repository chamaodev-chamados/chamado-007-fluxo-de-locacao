INSERT INTO vehicle (plate, model, category, daily_rate) VALUES
    ('RTL1A23', 'Fiat Argo 1.0', 'HATCH', 119.90),
    ('RTL4B56', 'Volkswagen Virtus', 'SEDAN', 159.90),
    ('RTL7C89', 'Jeep Renegade', 'SUV', 249.90);

INSERT INTO customer (name, license_number, license_expires_on) VALUES
    ('Marina Duarte', '01234567890', DATEADD('YEAR', 3, CURRENT_DATE)),
    ('Caio Ferraz', '09876543210', DATEADD('YEAR', 1, CURRENT_DATE));

INSERT INTO rental (vehicle_id, customer_id, status, pickup_at, return_due_at, daily_rate, rental_amount) VALUES
    (2, 1, 'RESERVED',
     DATEADD('HOUR', 10, CAST(DATEADD('DAY', 7, CURRENT_DATE) AS TIMESTAMP)),
     DATEADD('HOUR', 10, CAST(DATEADD('DAY', 10, CURRENT_DATE) AS TIMESTAMP)),
     159.90, 479.70);
