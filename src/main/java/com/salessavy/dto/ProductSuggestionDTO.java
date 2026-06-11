package com.salessavy.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductSuggestionDTO {
    private Long id;
    private String name;
    private Double price;
    private String imageUrl;
}
