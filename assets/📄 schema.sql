CREATE TABLE item (
    item_id VARCHAR(20) PRIMARY KEY,
    vendor_id VARCHAR(20),
    brand_id VARCHAR(20),
    price INT
);

CREATE TABLE coupon (
    coupon_issue_id VARCHAR(20) PRIMARY KEY,
    coupon_id VARCHAR(20),
    member_id VARCHAR(20),
    issued_at TIMESTAMP,
    used_at TIMESTAMP,
    usable_start_at TIMESTAMP,
    usable_end_at TIMESTAMP
);