package com.salessavy.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DashboardStats {
    private long totalUsers;
    private long totalProducts;
    private long totalOrders;
    private double totalRevenue;
    private long pendingOrders;
    private long deliveredOrders;
    private double monthlyRevenue;
    private long lowStockCount;
    private java.util.List<TopProductDTO> topProducts;
    private java.util.List<LowStockProductDTO> lowStockProducts;
}
