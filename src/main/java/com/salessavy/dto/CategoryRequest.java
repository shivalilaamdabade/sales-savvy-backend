package com.salessavy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CategoryRequest {
    @NotBlank(message = "Category name is required")
    private String categoryName;
}
