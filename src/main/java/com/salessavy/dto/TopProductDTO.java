package com.salessavy.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TopProductDTO {
    private Long productId;
    private String productName;
    private Long unitsSold;
    private Double revenue;
}
