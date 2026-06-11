package com.salessavy.config;

import com.salessavy.entity.*;
import com.salessavy.enums.OrderStatus;
import com.salessavy.enums.Role;
import com.salessavy.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final CouponRepository couponRepository;
    private final ReviewRepository reviewRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        User admin = saveUser("Admin", "admin@salessavy.com", "admin123", Role.ADMIN);
        User john = saveUser("John Doe", "john@example.com", "customer123", Role.CUSTOMER);
        User testUser = saveUser("Test User", "test@example.com", "test123", Role.CUSTOMER);
        User sarah = saveUser("Sarah Miller", "sarah@example.com", "customer123", Role.CUSTOMER);
        User mike = saveUser("Mike Chen", "mike@example.com", "customer123", Role.CUSTOMER);

        Map<String, Category> categories = new HashMap<>();
        for (String name : ProductCatalog.CATEGORIES) {
            categories.put(name, categoryRepository.save(Category.builder().categoryName(name).build()));
        }

        Map<String, Product> productsByName = new HashMap<>();
        for (String catName : ProductCatalog.CATEGORIES) {
            Category cat = categories.get(catName);
            for (ProductCatalog.ProductSeed seed : ProductCatalog.forCategory(catName)) {
                Product p = productRepository.save(Product.builder()
                        .name(seed.name())
                        .description(seed.description())
                        .price(seed.price())
                        .imageUrl(seed.imageUrl())
                        .stock(seed.stock())
                        .category(cat)
                        .avgRating(0.0)
                        .build());
                productsByName.put(seed.name(), p);
            }
        }

        seedCoupons();
        seedReviews(john, sarah, mike, productsByName);
        seedSampleOrders(john, sarah, productsByName);
    }

    private User saveUser(String name, String email, String password, Role role) {
        User user = userRepository.save(User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(role)
                .build());
        cartRepository.save(Cart.builder().user(user).build());
        return user;
    }

    private void seedCoupons() {
        couponRepository.save(Coupon.builder()
                .code("WELCOME10")
                .description("10% off your first order")
                .discountPercent(10.0)
                .minOrderAmount(50.0)
                .validUntil(LocalDateTime.now().plusMonths(6))
                .active(true)
                .usageLimit(500)
                .build());

        couponRepository.save(Coupon.builder()
                .code("SAVE20")
                .description("20% off orders over $100")
                .discountPercent(20.0)
                .minOrderAmount(100.0)
                .validUntil(LocalDateTime.now().plusMonths(3))
                .active(true)
                .usageLimit(200)
                .build());

        couponRepository.save(Coupon.builder()
                .code("FLAT15")
                .description("$15 off orders over $75")
                .discountPercent(0.0)
                .flatDiscount(15.0)
                .minOrderAmount(75.0)
                .validUntil(LocalDateTime.now().plusMonths(4))
                .active(true)
                .usageLimit(300)
                .build());

        couponRepository.save(Coupon.builder()
                .code("SUMMER25")
                .description("Summer sale - 25% off everything")
                .discountPercent(25.0)
                .minOrderAmount(150.0)
                .validUntil(LocalDateTime.now().plusMonths(2))
                .active(true)
                .usageLimit(100)
                .build());
    }

    private void seedReviews(User john, User sarah, User mike, Map<String, Product> products) {
        addReview(john, products.get("Sony WH-1000XM5 Headphones"), 5, "Best headphones I've ever owned. Noise cancellation is incredible!");
        addReview(sarah, products.get("Sony WH-1000XM5 Headphones"), 4, "Great sound quality, slightly heavy for long sessions.");
        addReview(mike, products.get("Nike Air Max 90"), 5, "Super comfortable and stylish. Perfect everyday sneakers.");
        addReview(john, products.get("Atomic Habits - James Clear"), 5, "Life-changing book. Everyone should read this.");
        addReview(sarah, products.get("Dyson V15 Detect Vacuum"), 5, "Worth every penny. My floors have never been cleaner.");
        addReview(mike, products.get("Nintendo Switch OLED"), 5, "Amazing display upgrade. Kids love it!");
        addReview(john, products.get("CeraVe Moisturizing Cream"), 4, "Great for dry skin. Dermatologist recommended.");
        addReview(sarah, products.get("Premium Arabica Coffee Beans"), 5, "Rich flavor, best coffee I've brewed at home.");
        addReview(mike, products.get("Manduka Pro Yoga Mat"), 4, "Excellent grip and cushioning. A bit pricey but durable.");
        addReview(john, products.get("MacBook Pro 14\" M3"), 5, "Blazing fast for development work. Battery lasts all day.");
    }

    private void addReview(User user, Product product, int rating, String comment) {
        if (product == null) return;
        reviewRepository.save(Review.builder()
                .user(user)
                .product(product)
                .rating(rating)
                .comment(comment)
                .build());
        Double avg = reviewRepository.getAverageRatingByProductId(product.getId());
        product.setAvgRating(Math.round(avg * 10.0) / 10.0);
        productRepository.save(product);
    }

    private void seedSampleOrders(User john, User sarah, Map<String, Product> products) {
        createOrder(john, OrderStatus.DELIVERED, List.of(
                entry(products.get("Sony WH-1000XM5 Headphones"), 1),
                entry(products.get("JBL Flip 6 Speaker"), 1)
        ), "WELCOME10", 48.0);

        createOrder(sarah, OrderStatus.SHIPPED, List.of(
                entry(products.get("North Face Puffer Jacket"), 1)
        ), null, 0.0);

        createOrder(john, OrderStatus.CONFIRMED, List.of(
                entry(products.get("Atomic Habits - James Clear"), 2),
                entry(products.get("Premium Arabica Coffee Beans"), 1)
        ), "FLAT15", 15.0);

        createOrder(sarah, OrderStatus.DELIVERED, List.of(
                entry(products.get("Nintendo Switch OLED"), 1),
                entry(products.get("PlayStation 5 DualSense Controller"), 2)
        ), "SAVE20", 98.0);
    }

    private record OrderEntry(Product product, int qty) {}

    private OrderEntry entry(Product product, int qty) {
        return new OrderEntry(product, qty);
    }

    private void createOrder(User user, OrderStatus status, List<OrderEntry> items, String coupon, double discount) {
        double subtotal = items.stream()
                .filter(e -> e.product() != null)
                .mapToDouble(e -> e.product().getPrice() * e.qty())
                .sum();

        Order order = orderRepository.save(Order.builder()
                .user(user)
                .totalAmount(subtotal - discount)
                .status(status)
                .couponCode(coupon)
                .discountAmount(discount)
                .build());

        for (OrderEntry entry : items) {
            if (entry.product() == null) continue;
            Product p = entry.product();
            orderItemRepository.save(OrderItem.builder()
                    .order(order)
                    .product(p)
                    .quantity(entry.qty())
                    .price(p.getPrice())
                    .build());
            p.setStock(Math.max(0, p.getStock() - entry.qty()));
            productRepository.save(p);
        }
    }
}
