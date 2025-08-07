-- 상품 데이터 초기화
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM001', 'VENDOR001', 'BRAND001', 10000);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM002', 'VENDOR002', 'BRAND004', 5000);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM003', 'VENDOR003', 'BRAND004', 1300);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM004', 'VENDOR002', 'BRAND004', 999);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM005', 'VENDOR003', 'BRAND004', 2550);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM006', 'VENDOR001', 'BRAND002', 3670);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM007', 'VENDOR001', 'BRAND003', 4880);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM008', 'VENDOR004', 'BRAND005', 7600);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM009', 'VENDOR005', 'BRAND005', 1500);
INSERT INTO item (item_id, vendor_id, brand_id, price) VALUES ('ITEM010', 'VENDOR005', 'BRAND005', 500);

-- 쿠폰 데이터 초기화
INSERT INTO coupon (coupon_issue_id, coupon_id, member_id, issued_at, used_at, usable_start_at, usable_end_at)
VALUES ('1', '10000000001', '10000', '2025-06-30 11:00:53', null, '2025-07-01 00:00:00', '2025-07-31 23:59:59');

INSERT INTO coupon (coupon_issue_id, coupon_id, member_id, issued_at, used_at, usable_start_at, usable_end_at)
VALUES ('2', '10000000001', '10000', '2025-06-30 11:00:53', null, '2025-07-01 00:00:00', '2025-07-31 23:59:59');

INSERT INTO coupon (coupon_issue_id, coupon_id, member_id, issued_at, used_at, usable_start_at, usable_end_at)
VALUES ('3', '10000000001', '10000', '2025-06-30 16:30:11', null, '2025-07-01 00:00:00', '2025-07-08 23:59:59');

INSERT INTO coupon (coupon_issue_id, coupon_id, member_id, issued_at, used_at, usable_start_at, usable_end_at)
VALUES ('4', '10000000002', '10000', '2025-06-30 23:33:31', '2025-07-14 11:22:53', '2025-07-01 00:00:00', '2025-08-01 23:59:59');

INSERT INTO coupon (coupon_issue_id, coupon_id, member_id, issued_at, used_at, usable_start_at, usable_end_at)
VALUES ('5', '10000000002', '10000', '2025-06-30 23:33:31', null, '2025-07-01 00:00:00', '2025-08-01 23:59:59');

INSERT INTO coupon (coupon_issue_id, coupon_id, member_id, issued_at, used_at, usable_start_at, usable_end_at)
VALUES ('6', '10000000001', '20000', '2025-07-02 13:21:55', null, '2025-07-01 00:00:00', '2025-07-31 23:59:59');

INSERT INTO coupon (coupon_issue_id, coupon_id, member_id, issued_at, used_at, usable_start_at, usable_end_at)
VALUES ('7', '10000000002', '20000', '2025-07-02 13:21:55', null, '2025-07-01 00:00:00', '2025-08-01 23:59:59');