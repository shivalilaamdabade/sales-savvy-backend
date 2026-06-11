package com.salessavy.controller;

import com.salessavy.dto.*;
import com.salessavy.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderDTO>> placeOrder(
            Authentication authentication,
            @RequestBody(required = false) PlaceOrderRequest request) {
        String couponCode = request != null ? request.getCouponCode() : null;
        return ResponseEntity.ok(ApiResponse.success("Order placed successfully",
                orderService.placeOrder(authentication.getName(), couponCode)));
    }

    @PostMapping("/{id}/reorder")
    public ResponseEntity<ApiResponse<OrderDTO>> reorder(
            Authentication authentication,
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Order placed successfully",
                orderService.reorder(authentication.getName(), id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderDTO>>> getMyOrders(Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success(orderService.getUserOrders(authentication.getName())));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderDTO>> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(orderService.getOrderById(id)));
    }
}
