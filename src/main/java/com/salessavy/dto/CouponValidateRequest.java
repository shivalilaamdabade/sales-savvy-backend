package com.salessavy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CouponValidateRequest {
    @NotBlank
    private String code;

    @NotNull
    private Double orderAmount;
}
