package com.salessavy.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LowStockProductDTO {
    private Long id;
    private String name;
    private Integer stock;
    private String categoryName;
}
