INSERT INTO tri_app_users (id, name, email, role, created_at)
VALUES ('11111111-1111-1111-1111-111111111111', 'Admin', 'admin@example.com', 'SUPER_ADMIN', NOW())
ON CONFLICT (id) DO NOTHING;

INSERT INTO tri_app_categories (id, name, icon_url, sort_order) VALUES
('20000000-0000-0000-0000-000000000001', 'Fruits', 'https://picsum.photos/seed/cat1/120', 1),
('20000000-0000-0000-0000-000000000002', 'Vegetables', 'https://picsum.photos/seed/cat2/120', 2),
('20000000-0000-0000-0000-000000000003', 'Dairy', 'https://picsum.photos/seed/cat3/120', 3),
('20000000-0000-0000-0000-000000000004', 'Bakery', 'https://picsum.photos/seed/cat4/120', 4),
('20000000-0000-0000-0000-000000000005', 'Snacks', 'https://picsum.photos/seed/cat5/120', 5),
('20000000-0000-0000-0000-000000000006', 'Drinks', 'https://picsum.photos/seed/cat6/120', 6),
('20000000-0000-0000-0000-000000000007', 'Household', 'https://picsum.photos/seed/cat7/120', 7),
('20000000-0000-0000-0000-000000000008', 'Personal Care', 'https://picsum.photos/seed/cat8/120', 8),
('20000000-0000-0000-0000-000000000009', 'Baby', 'https://picsum.photos/seed/cat9/120', 9),
('20000000-0000-0000-0000-000000000010', 'Pet', 'https://picsum.photos/seed/cat10/120', 10)
ON CONFLICT (id) DO NOTHING;

INSERT INTO tri_app_products (id, title, description, image_url, price, mrp, category_id, rating, active, created_at) VALUES
('30000000-0000-0000-0000-000000000001', 'Fresh Apples', 'Crisp and sweet apples.', 'https://picsum.photos/seed/prod1/300/300', 3.99, 4.50, '20000000-0000-0000-0000-000000000001', 4.6, true, NOW()),
('30000000-0000-0000-0000-000000000002', 'Banana Bunch', 'Energy booster bananas.', 'https://picsum.photos/seed/prod2/300/300', 2.49, 3.10, '20000000-0000-0000-0000-000000000001', 4.3, true, NOW()),
('30000000-0000-0000-0000-000000000003', 'Organic Spinach', 'Fresh organic spinach leaves.', 'https://picsum.photos/seed/prod3/300/300', 2.99, 3.60, '20000000-0000-0000-0000-000000000002', 4.2, true, NOW()),
('30000000-0000-0000-0000-000000000004', 'Tomatoes', 'Juicy red tomatoes.', 'https://picsum.photos/seed/prod4/300/300', 1.99, 2.30, '20000000-0000-0000-0000-000000000002', 4.1, true, NOW()),
('30000000-0000-0000-0000-000000000005', 'Whole Milk', 'Creamy whole milk 1L.', 'https://picsum.photos/seed/prod5/300/300', 1.79, 2.20, '20000000-0000-0000-0000-000000000003', 4.4, true, NOW()),
('30000000-0000-0000-0000-000000000006', 'Greek Yogurt', 'Protein rich yogurt.', 'https://picsum.photos/seed/prod6/300/300', 2.29, 2.80, '20000000-0000-0000-0000-000000000003', 4.5, true, NOW()),
('30000000-0000-0000-0000-000000000007', 'Sourdough Bread', 'Fresh baked bread.', 'https://picsum.photos/seed/prod7/300/300', 3.49, 3.99, '20000000-0000-0000-0000-000000000004', 4.7, true, NOW()),
('30000000-0000-0000-0000-000000000008', 'Croissants', 'Butter croissants pack.', 'https://picsum.photos/seed/prod8/300/300', 4.20, 4.80, '20000000-0000-0000-0000-000000000004', 4.2, true, NOW()),
('30000000-0000-0000-0000-000000000009', 'Potato Chips', 'Crispy salted chips.', 'https://picsum.photos/seed/prod9/300/300', 2.10, 2.60, '20000000-0000-0000-0000-000000000005', 4.0, true, NOW()),
('30000000-0000-0000-0000-000000000010', 'Mixed Nuts', 'Roasted nut mix.', 'https://picsum.photos/seed/prod10/300/300', 5.50, 6.20, '20000000-0000-0000-0000-000000000005', 4.6, true, NOW()),
('30000000-0000-0000-0000-000000000011', 'Sparkling Water', 'Refreshing fizzy water.', 'https://picsum.photos/seed/prod11/300/300', 1.20, 1.50, '20000000-0000-0000-0000-000000000006', 4.1, true, NOW()),
('30000000-0000-0000-0000-000000000012', 'Cold Brew', 'Chilled coffee drink.', 'https://picsum.photos/seed/prod12/300/300', 3.20, 3.80, '20000000-0000-0000-0000-000000000006', 4.5, true, NOW()),
('30000000-0000-0000-0000-000000000013', 'Laundry Pods', 'Concentrated detergent.', 'https://picsum.photos/seed/prod13/300/300', 7.99, 9.20, '20000000-0000-0000-0000-000000000007', 4.3, true, NOW()),
('30000000-0000-0000-0000-000000000014', 'Kitchen Towels', 'Absorbent paper towels.', 'https://picsum.photos/seed/prod14/300/300', 4.80, 5.50, '20000000-0000-0000-0000-000000000007', 4.2, true, NOW()),
('30000000-0000-0000-0000-000000000015', 'Face Wash', 'Gentle daily cleanser.', 'https://picsum.photos/seed/prod15/300/300', 6.30, 7.00, '20000000-0000-0000-0000-000000000008', 4.4, true, NOW()),
('30000000-0000-0000-0000-000000000016', 'Body Lotion', 'Hydrating lotion.', 'https://picsum.photos/seed/prod16/300/300', 5.90, 6.70, '20000000-0000-0000-0000-000000000008', 4.5, true, NOW()),
('30000000-0000-0000-0000-000000000017', 'Baby Wipes', 'Soft baby wipes.', 'https://picsum.photos/seed/prod17/300/300', 3.40, 4.00, '20000000-0000-0000-0000-000000000009', 4.7, true, NOW()),
('30000000-0000-0000-0000-000000000018', 'Diapers', 'Comfort fit diapers.', 'https://picsum.photos/seed/prod18/300/300', 12.90, 14.50, '20000000-0000-0000-0000-000000000009', 4.6, true, NOW()),
('30000000-0000-0000-0000-000000000019', 'Dog Food', 'Healthy dog meal.', 'https://picsum.photos/seed/prod19/300/300', 10.99, 12.40, '20000000-0000-0000-0000-000000000010', 4.3, true, NOW()),
('30000000-0000-0000-0000-000000000020', 'Cat Treats', 'Tasty cat snacks.', 'https://picsum.photos/seed/prod20/300/300', 4.40, 5.10, '20000000-0000-0000-0000-000000000010', 4.1, true, NOW()),
('30000000-0000-0000-0000-000000000021', 'Orange Juice', 'Fresh squeezed OJ.', 'https://picsum.photos/seed/prod21/300/300', 3.10, 3.80, '20000000-0000-0000-0000-000000000006', 4.3, true, NOW()),
('30000000-0000-0000-0000-000000000022', 'Granola Bars', 'Healthy snack bars.', 'https://picsum.photos/seed/prod22/300/300', 4.10, 4.90, '20000000-0000-0000-0000-000000000005', 4.2, true, NOW()),
('30000000-0000-0000-0000-000000000023', 'Cheddar Cheese', 'Aged cheddar block.', 'https://picsum.photos/seed/prod23/300/300', 4.80, 5.60, '20000000-0000-0000-0000-000000000003', 4.6, true, NOW()),
('30000000-0000-0000-0000-000000000024', 'Ice Cream', 'Vanilla ice cream tub.', 'https://picsum.photos/seed/prod24/300/300', 6.20, 6.90, '20000000-0000-0000-0000-000000000003', 4.7, true, NOW()),
('30000000-0000-0000-0000-000000000025', 'Salad Mix', 'Ready salad pack.', 'https://picsum.photos/seed/prod25/300/300', 3.60, 4.10, '20000000-0000-0000-0000-000000000002', 4.2, true, NOW()),
('30000000-0000-0000-0000-000000000026', 'Avocados', 'Creamy avocados.', 'https://picsum.photos/seed/prod26/300/300', 4.50, 5.00, '20000000-0000-0000-0000-000000000001', 4.5, true, NOW()),
('30000000-0000-0000-0000-000000000027', 'Bagels', 'Fresh bagel pack.', 'https://picsum.photos/seed/prod27/300/300', 3.80, 4.20, '20000000-0000-0000-0000-000000000004', 4.3, true, NOW()),
('30000000-0000-0000-0000-000000000028', 'Granulated Sugar', 'Kitchen essential.', 'https://picsum.photos/seed/prod28/300/300', 2.90, 3.40, '20000000-0000-0000-0000-000000000007', 4.1, true, NOW()),
('30000000-0000-0000-0000-000000000029', 'Shampoo', 'Herbal shampoo.', 'https://picsum.photos/seed/prod29/300/300', 5.30, 6.00, '20000000-0000-0000-0000-000000000008', 4.0, true, NOW()),
('30000000-0000-0000-0000-000000000030', 'Pet Shampoo', 'Gentle pet shampoo.', 'https://picsum.photos/seed/prod30/300/300', 6.10, 6.90, '20000000-0000-0000-0000-000000000010', 4.2, true, NOW())
ON CONFLICT (id) DO NOTHING;

INSERT INTO tri_app_banners (id, image_url, deeplink, sort_order, active) VALUES
('40000000-0000-0000-0000-000000000001', 'https://picsum.photos/seed/banner1/800/400', '/promo/spring', 1, true),
('40000000-0000-0000-0000-000000000002', 'https://picsum.photos/seed/banner2/800/400', '/promo/fresh', 2, true),
('40000000-0000-0000-0000-000000000003', 'https://picsum.photos/seed/banner3/800/400', '/promo/deals', 3, true),
('40000000-0000-0000-0000-000000000004', 'https://picsum.photos/seed/banner4/800/400', '/promo/saver', 4, true),
('40000000-0000-0000-0000-000000000005', 'https://picsum.photos/seed/banner5/800/400', '/promo/weekly', 5, true),
('40000000-0000-0000-0000-000000000006', 'https://picsum.photos/seed/banner6/800/400', '/promo/new', 6, true)
ON CONFLICT (id) DO NOTHING;

INSERT INTO tri_app_deals (id, product_id, off_pct, tag, starts_at, ends_at, active) VALUES
('50000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000001', 20, 'Fresh Picks', NOW() - INTERVAL '1 day', NOW() + INTERVAL '5 days', true),
('50000000-0000-0000-0000-000000000002', '30000000-0000-0000-0000-000000000002', 15, 'Morning Boost', NOW() - INTERVAL '2 days', NOW() + INTERVAL '3 days', true),
('50000000-0000-0000-0000-000000000003', '30000000-0000-0000-0000-000000000003', 10, 'Green Treat', NOW() - INTERVAL '1 day', NOW() + INTERVAL '2 days', true),
('50000000-0000-0000-0000-000000000004', '30000000-0000-0000-0000-000000000004', 25, 'Daily Value', NOW() - INTERVAL '3 days', NOW() + INTERVAL '4 days', true),
('50000000-0000-0000-0000-000000000005', '30000000-0000-0000-0000-000000000005', 18, 'Dairy Delight', NOW() - INTERVAL '1 day', NOW() + INTERVAL '6 days', true),
('50000000-0000-0000-0000-000000000006', '30000000-0000-0000-0000-000000000006', 12, 'Protein Boost', NOW() - INTERVAL '1 day', NOW() + INTERVAL '2 days', true),
('50000000-0000-0000-0000-000000000007', '30000000-0000-0000-0000-000000000007', 8, 'Bakery Special', NOW() - INTERVAL '1 day', NOW() + INTERVAL '7 days', true),
('50000000-0000-0000-0000-000000000008', '30000000-0000-0000-0000-000000000008', 22, 'Snack Time', NOW() - INTERVAL '1 day', NOW() + INTERVAL '5 days', true),
('50000000-0000-0000-0000-000000000009', '30000000-0000-0000-0000-000000000009', 14, 'Crunchy Deal', NOW() - INTERVAL '1 day', NOW() + INTERVAL '4 days', true),
('50000000-0000-0000-0000-000000000010', '30000000-0000-0000-0000-000000000010', 16, 'Nutri Mix', NOW() - INTERVAL '1 day', NOW() + INTERVAL '3 days', true),
('50000000-0000-0000-0000-000000000011', '30000000-0000-0000-0000-000000000011', 19, 'Sparkle', NOW() - INTERVAL '1 day', NOW() + INTERVAL '4 days', true),
('50000000-0000-0000-0000-000000000012', '30000000-0000-0000-0000-000000000012', 21, 'Chill Brew', NOW() - INTERVAL '1 day', NOW() + INTERVAL '5 days', true),
('50000000-0000-0000-0000-000000000013', '30000000-0000-0000-0000-000000000013', 11, 'Home Care', NOW() - INTERVAL '1 day', NOW() + INTERVAL '4 days', true),
('50000000-0000-0000-0000-000000000014', '30000000-0000-0000-0000-000000000014', 9, 'Cleaning Crew', NOW() - INTERVAL '1 day', NOW() + INTERVAL '2 days', true),
('50000000-0000-0000-0000-000000000015', '30000000-0000-0000-0000-000000000015', 13, 'Skin Love', NOW() - INTERVAL '1 day', NOW() + INTERVAL '6 days', true),
('50000000-0000-0000-0000-000000000016', '30000000-0000-0000-0000-000000000016', 17, 'Glow Up', NOW() - INTERVAL '1 day', NOW() + INTERVAL '5 days', true)
ON CONFLICT (id) DO NOTHING;