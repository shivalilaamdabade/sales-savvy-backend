package com.salessavy.dto;

import com.salessavy.enums.OrderStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderDTO {
    private Long id;
    private Long userId;
    private String userName;
    private Double totalAmount;
    private LocalDateTime orderDate;
    private OrderStatus status;
    private String couponCode;
    private Double discountAmount;
    private List<OrderItemDTO> items;
}
