package com.salessavy.config;

import java.util.List;

public final class ProductCatalog {

    public record ProductSeed(String name, String description, double price, String imageUrl, int stock) {}

    public static List<ProductSeed> forCategory(String category) {
        return switch (category) {
            case "Electronics" -> List.of(
                new ProductSeed("Sony WH-1000XM5 Headphones", "Industry-leading noise cancellation with 30-hour battery and multipoint connection", 349.99, "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500", 45),
                new ProductSeed("Apple Watch Series 9", "Advanced health sensors, always-on Retina display, and crash detection", 399.99, "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500", 35),
                new ProductSeed("MacBook Pro 14\" M3", "Powerful laptop for professionals with Liquid Retina XDR display", 1999.99, "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=500", 20),
                new ProductSeed("Samsung Galaxy S24 Ultra", "200MP camera, S Pen support, and titanium frame design", 1299.99, "https://images.unsplash.com/photo-1610945415295-d9bbf067e59c?w=500", 40),
                new ProductSeed("iPad Air M2", "10.9-inch Liquid Retina display with Apple Pencil support", 599.99, "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=500", 55),
                new ProductSeed("JBL Flip 6 Speaker", "Portable waterproof Bluetooth speaker with 12 hours playtime", 129.99, "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=500", 80),
                new ProductSeed("Logitech MX Master 3S", "Ergonomic wireless mouse with 8K DPI sensor", 99.99, "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=500", 90),
                new ProductSeed("Anker 737 Power Bank", "24000mAh portable charger with 140W USB-C output", 149.99, "https://images.unsplash.com/photo-1609091839311-9aa442c6e774?w=500", 120),
                new ProductSeed("Ring Video Doorbell", "1080p HD video, motion detection, and two-way talk", 99.99, "https://images.unsplash.com/photo-1558002038-1055907df827?w=500", 65),
                new ProductSeed("Kindle Paperwhite", "6.8-inch glare-free display with adjustable warm light", 139.99, "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=500", 75)
            );
            case "Clothing" -> List.of(
                new ProductSeed("Premium Cotton Crew Neck Tee", "100% organic cotton, pre-shrunk, available in 12 colors", 29.99, "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=500", 200),
                new ProductSeed("Levi's 501 Original Jeans", "Classic straight fit denim with button fly", 79.99, "https://images.unsplash.com/photo-1542272604-787c3835535d?w=500", 150),
                new ProductSeed("North Face Puffer Jacket", "700-fill goose down insulation, water-resistant shell", 249.99, "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=500", 60),
                new ProductSeed("Nike Air Max 90", "Iconic cushioning with leather and mesh upper", 129.99, "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500", 85),
                new ProductSeed("Ralph Lauren Polo Shirt", "Classic fit pique polo in signature colors", 89.99, "https://images.unsplash.com/photo-1586363104862-3a5e2ab60d99?w=500", 100),
                new ProductSeed("Adidas Ultraboost Running Shoes", "Responsive Boost midsole with Primeknit upper", 179.99, "https://images.unsplash.com/photo-1606107557195-0e29a4b5b4aa?w=500", 70),
                new ProductSeed("Cashmere V-Neck Sweater", "Luxuriously soft 100% cashmere knit sweater", 159.99, "https://images.unsplash.com/photo-1576566588028-4147f3842f27?w=500", 45),
                new ProductSeed("Linen Summer Dress", "Breathable linen midi dress with side pockets", 69.99, "https://images.unsplash.com/photo-1595777457583-95e059d581b8?w=500", 55),
                new ProductSeed("Wool Blend Blazer", "Tailored fit blazer for business and casual wear", 199.99, "https://images.unsplash.com/photo-1594938298603-c8148c4dae35?w=500", 40)
            );
            case "Books" -> List.of(
                new ProductSeed("Atomic Habits - James Clear", "Tiny changes, remarkable results. Build good habits and break bad ones", 16.99, "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=500", 300),
                new ProductSeed("The Psychology of Money", "Timeless lessons on wealth, greed, and happiness by Morgan Housel", 14.99, "https://images.unsplash.com/photo-1589829085413-56de8ae18c73?w=500", 250),
                new ProductSeed("Clean Code - Robert Martin", "A handbook of agile software craftsmanship for developers", 39.99, "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=500", 180),
                new ProductSeed("Sapiens - Yuval Noah Harari", "A brief history of humankind from the Stone Age to the present", 18.99, "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=500", 220),
                new ProductSeed("Deep Work - Cal Newport", "Rules for focused success in a distracted world", 15.99, "https://images.unsplash.com/photo-1495446815901-a7297e633e8d?w=500", 190),
                new ProductSeed("The Lean Startup", "How today's entrepreneurs use continuous innovation", 17.99, "https://images.unsplash.com/photo-1457369804613-52decb960db2?w=500", 160),
                new ProductSeed("Design Patterns in Java", "Gang of Four patterns explained with modern Java examples", 44.99, "https://images.unsplash.com/photo-1532012197187-72fccbb0c371?w=500", 95),
                new ProductSeed("Harry Potter Complete Collection", "All 7 books in a beautiful boxed hardcover set", 89.99, "https://images.unsplash.com/photo-1621357879723-4d2ddf0d1f33?w=500", 50)
            );
            case "Home & Garden" -> List.of(
                new ProductSeed("Dyson V15 Detect Vacuum", "Laser dust detection with powerful suction and HEPA filtration", 649.99, "https://images.unsplash.com/photo-1558317374-067fb5f30001?w=500", 25),
                new ProductSeed("Nespresso Vertuo Coffee Maker", "One-touch brewing with barcode reading technology", 179.99, "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=500", 55),
                new ProductSeed("Ceramic Plant Pot Set", "Set of 5 handcrafted pots with drainage trays", 49.99, "https://images.unsplash.com/photo-1485955900006-10f4d324d411?w=500", 90),
                new ProductSeed("Philips Hue Smart Bulb Starter Kit", "Color ambiance lighting with app and voice control", 129.99, "https://images.unsplash.com/photo-1507473885765-e6ed057ab6fe?w=500", 70),
                new ProductSeed("Memory Foam Mattress Topper", "3-inch gel-infused topper for pressure relief", 89.99, "https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=500", 45),
                new ProductSeed("KitchenAid Stand Mixer", "5-quart tilt-head mixer with 10 speed settings", 379.99, "https://images.unsplash.com/photo-1585515320310-259814833e62?w=500", 30),
                new ProductSeed("Bamboo Cutting Board Set", "Eco-friendly boards with juice grooves, set of 3", 34.99, "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=500", 110),
                new ProductSeed("Indoor Herb Garden Kit", "LED grow light with basil, mint, and parsley seeds", 59.99, "https://images.unsplash.com/photo-1466692476866-aef1dfb1e735?w=500", 65)
            );
            case "Sports" -> List.of(
                new ProductSeed("Manduka Pro Yoga Mat", "High-density cushion with lifetime guarantee", 119.99, "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=500", 80),
                new ProductSeed("Hydro Flask 32oz Bottle", "TempShield insulation keeps drinks cold 24 hours", 44.99, "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=500", 150),
                new ProductSeed("Bowflex Adjustable Dumbbells", "5-52.5 lbs per dumbbell, space-saving design", 349.99, "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=500", 20),
                new ProductSeed("Wilson Pro Tennis Racket", "Graphite frame with optimal power and control", 199.99, "https://images.unsplash.com/photo-1622163641175-59a8b1a064fb?w=500", 35),
                new ProductSeed("Garmin Forerunner 255", "GPS running watch with advanced training metrics", 299.99, "https://images.unsplash.com/photo-1575311373937-040b8e1fd5b6?w=500", 40),
                new ProductSeed("Speedo Competition Goggles", "Anti-fog mirrored lenses with UV protection", 24.99, "https://images.unsplash.com/photo-1530549387789-4c1017266635?w=500", 200),
                new ProductSeed("Spalding NBA Basketball", "Official size and weight indoor/outdoor ball", 29.99, "https://images.unsplash.com/photo-1546519638-68e109498ffc?w=500", 95),
                new ProductSeed("Fitbit Charge 6", "Advanced fitness tracker with built-in GPS", 159.99, "https://images.unsplash.com/photo-1576243008060-4a7632941d1d?w=500", 60)
            );
            case "Beauty & Personal Care" -> List.of(
                new ProductSeed("CeraVe Moisturizing Cream", "Dermatologist-developed with ceramides and hyaluronic acid", 18.99, "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=500", 250),
                new ProductSeed("Dyson Airwrap Complete", "Multi-styler for curling, smoothing, and drying", 599.99, "https://images.unsplash.com/photo-1522338242992-e1a54906a8da?w=500", 15),
                new ProductSeed("Oral-B iO Series 9", "AI-powered electric toothbrush with smart pressure sensor", 249.99, "https://images.unsplash.com/photo-1607613009820-a29f7bb81c04?w=500", 55),
                new ProductSeed("The Ordinary Niacinamide Serum", "10% niacinamide + 1% zinc for blemish-prone skin", 12.99, "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=500", 300),
                new ProductSeed("Charlotte Tilbury Pillow Talk Lipstick", "Universally flattering nude-pink matte lipstick", 34.99, "https://images.unsplash.com/photo-1586495777744-4413d210d2d8?w=500", 120),
                new ProductSeed("Olaplex Hair Repair Set", "Complete bond-building treatment for damaged hair", 89.99, "https://images.unsplash.com/photo-1527799820374-dcf8d9a5c6e5?w=500", 75),
                new ProductSeed("Braun Series 9 Shaver", "SyncroSonic technology with 5 shaving elements", 279.99, "https://images.unsplash.com/photo-1621607512210-68465bd92cb2?w=500", 40),
                new ProductSeed("Aesop Hand Wash", "Gentle botanical cleanser with mandarin rind", 39.99, "https://images.unsplash.com/photo-1600850271777-3a4d0b6e0e0e?w=500", 85)
            );
            case "Toys & Games" -> List.of(
                new ProductSeed("LEGO Star Wars Millennium Falcon", "7541-piece ultimate collector series set", 849.99, "https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=500", 12),
                new ProductSeed("Nintendo Switch OLED", "7-inch OLED screen with enhanced audio and 64GB storage", 349.99, "https://images.unsplash.com/photo-1578303512597-81e1ce1d0d28?w=500", 45),
                new ProductSeed("Monopoly Classic Board Game", "The world's favorite property trading game", 24.99, "https://images.unsplash.com/photo-1610893378651-b440886ee7ea?w=500", 180),
                new ProductSeed("Hot Wheels 50-Car Pack", "Collectible die-cast vehicles in assorted styles", 49.99, "https://images.unsplash.com/photo-1558060370-d644f0a58e73?w=500", 90),
                new ProductSeed("PlayStation 5 DualSense Controller", "Haptic feedback and adaptive triggers for immersive gaming", 69.99, "https://images.unsplash.com/photo-1606144042614-b2417e99c4e3?w=500", 70),
                new ProductSeed("Rubik's Cube Speed Cube", "Professional 3x3 puzzle with smooth turning mechanism", 14.99, "https://images.unsplash.com/photo-1576086213369-97a306d36557?w=500", 220),
                new ProductSeed("Nerf Elite 2.0 Blaster", "Motorized dart blaster with 50-dart drum", 39.99, "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=500", 100),
                new ProductSeed("Jenga Giant Tower Game", "Outdoor party game with 54 hardwood blocks", 79.99, "https://images.unsplash.com/photo-1606167668584-7871763cc9cd?w=500", 35)
            );
            case "Groceries" -> List.of(
                new ProductSeed("Organic Extra Virgin Olive Oil", "Cold-pressed Italian olive oil, 1 liter bottle", 24.99, "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=500", 200),
                new ProductSeed("Premium Arabica Coffee Beans", "Single-origin Ethiopian beans, medium roast, 1kg", 29.99, "https://images.unsplash.com/photo-1559056199-641a0ac7b55c?w=500", 150),
                new ProductSeed("Organic Honey Raw Unfiltered", "Pure wildflower honey from local beekeepers, 500g", 14.99, "https://images.unsplash.com/photo-1587049352846-4a222e784d38?w=500", 180),
                new ProductSeed("Artisan Dark Chocolate Box", "Assorted 70% cacao truffles, gift box of 24", 34.99, "https://images.unsplash.com/photo-1549007994-cb92aaebd54b?w=500", 95),
                new ProductSeed("Mixed Nuts Premium Selection", "Roasted almonds, cashews, walnuts - 1kg resealable bag", 19.99, "https://images.unsplash.com/photo-1599599810769-bcde5a160d2a?w=500", 220),
                new ProductSeed("Green Tea Matcha Powder", "Ceremonial grade Japanese matcha, 100g tin", 27.99, "https://images.unsplash.com/photo-1563823807862-5c3a2ff4c7eb?w=500", 130),
                new ProductSeed("Protein Granola Bars (12 Pack)", "High protein, low sugar, mixed berry flavor", 18.99, "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=500", 300),
                new ProductSeed("Basmati Rice Premium 5kg", "Aged long-grain basmati rice from the Himalayas", 22.99, "https://images.unsplash.com/photo-1586201375761-83865001e31c?w=500", 160)
            );
            default -> List.of();
        };
    }

    public static final List<String> CATEGORIES = List.of(
            "Electronics", "Clothing", "Books", "Home & Garden",
            "Sports", "Beauty & Personal Care", "Toys & Games", "Groceries"
    );
}
