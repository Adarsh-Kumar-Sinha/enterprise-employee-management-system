-- Reference data, not secrets. The first admin account is created from environment variables, not from SQL.
INSERT INTO leave_types (name, annual_quota, created_at, updated_at) VALUES
    ('Casual', 12, UTC_TIMESTAMP(6), UTC_TIMESTAMP(6)),
    ('Sick', 8, UTC_TIMESTAMP(6), UTC_TIMESTAMP(6)),
    ('Earned', 15, UTC_TIMESTAMP(6), UTC_TIMESTAMP(6));
