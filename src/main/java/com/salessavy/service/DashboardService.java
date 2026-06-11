package com.salessavy.service;

import com.salessavy.dto.DashboardStats;
import com.salessavy.dto.LowStockProductDTO;
import com.salessavy.dto.TopProductDTO;
import com.salessavy.entity.Product;
import com.salessavy.enums.OrderStatus;
import com.salessavy.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private static final int LOW_STOCK_THRESHOLD = 15;

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public DashboardStats getStats() {
        List<Product> lowStock = productRepository.findByStockLessThanEqual(LOW_STOCK_THRESHOLD);

        List<TopProductDTO> topProducts = orderItemRepository.findTopSellingProducts().stream()
                .limit(5)
                .map(row -> TopProductDTO.builder()
                        .productId((Long) row[0])
                        .productName((String) row[1])
                        .unitsSold(((Number) row[2]).longValue())
                        .revenue(((Number) row[3]).doubleValue())
                        .build())
                .toList();

        List<LowStockProductDTO> lowStockProducts = lowStock.stream()
                .limit(10)
                .map(p -> LowStockProductDTO.builder()
                        .id(p.getId())
                        .name(p.getName())
                        .stock(p.getStock())
                        .categoryName(p.getCategory().getCategoryName())
                        .build())
                .toList();

        return DashboardStats.builder()
                .totalUsers(userRepository.count())
                .totalProducts(productRepository.count())
                .totalOrders(orderRepository.count())
                .totalRevenue(orderRepository.getTotalRevenue())
                .monthlyRevenue(orderRepository.getMonthlyRevenue())
                .pendingOrders(orderRepository.countByStatus(OrderStatus.PENDING))
                .deliveredOrders(orderRepository.countByStatus(OrderStatus.DELIVERED))
                .lowStockCount(lowStock.size())
                .topProducts(topProducts)
                .lowStockProducts(lowStockProducts)
                .build();
    }
}
