package com.salessavy.dto;

import lombok.*;

import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CartDTO {
    private Long id;
    private List<CartItemDTO> items;
    private Double totalAmount;
}
