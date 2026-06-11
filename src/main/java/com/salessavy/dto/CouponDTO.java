package com.salessavy.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CouponDTO {
    private String code;
    private String description;
    private Double discountPercent;
    private Double flatDiscount;
    private Double minOrderAmount;
    private Double discountAmount;
}
