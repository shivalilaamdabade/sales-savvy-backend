package com.salessavy.service;

import com.salessavy.dto.CouponDTO;
import com.salessavy.entity.Coupon;
import com.salessavy.exception.BadRequestException;
import com.salessavy.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;

    public CouponDTO validateCoupon(String code, double orderAmount) {
        Coupon coupon = couponRepository.findByCodeIgnoreCase(code)
                .orElseThrow(() -> new BadRequestException("Invalid coupon code"));

        if (!coupon.getActive()) {
            throw new BadRequestException("This coupon is no longer active");
        }
        if (coupon.getValidUntil().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("This coupon has expired");
        }
        if (coupon.getUsedCount() >= coupon.getUsageLimit()) {
            throw new BadRequestException("This coupon has reached its usage limit");
        }
        if (orderAmount < coupon.getMinOrderAmount()) {
            throw new BadRequestException("Minimum order amount of $" + coupon.getMinOrderAmount() + " required");
        }

        double discount = calculateDiscount(coupon, orderAmount);

        return CouponDTO.builder()
                .code(coupon.getCode())
                .description(coupon.getDescription())
                .discountPercent(coupon.getDiscountPercent())
                .flatDiscount(coupon.getFlatDiscount())
                .minOrderAmount(coupon.getMinOrderAmount())
                .discountAmount(discount)
                .build();
    }

    @Transactional
    public double applyCoupon(String code, double orderAmount) {
        CouponDTO validated = validateCoupon(code, orderAmount);
        Coupon coupon = couponRepository.findByCodeIgnoreCase(code).orElseThrow();
        coupon.setUsedCount(coupon.getUsedCount() + 1);
        couponRepository.save(coupon);
        return validated.getDiscountAmount();
    }

    private double calculateDiscount(Coupon coupon, double orderAmount) {
        if (coupon.getFlatDiscount() != null && coupon.getFlatDiscount() > 0) {
            return Math.min(coupon.getFlatDiscount(), orderAmount);
        }
        return Math.round(orderAmount * coupon.getDiscountPercent() / 100.0 * 100.0) / 100.0;
    }
}
