package com.salessavy.controller;

import com.salessavy.dto.ApiResponse;
import com.salessavy.dto.CouponDTO;
import com.salessavy.dto.CouponValidateRequest;
import com.salessavy.service.CouponService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @PostMapping("/validate")
    public ResponseEntity<ApiResponse<CouponDTO>> validateCoupon(@Valid @RequestBody CouponValidateRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                couponService.validateCoupon(request.getCode(), request.getOrderAmount())));
    }
}
