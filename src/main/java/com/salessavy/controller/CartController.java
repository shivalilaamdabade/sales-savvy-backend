package com.salessavy.controller;

import com.salessavy.dto.*;
import com.salessavy.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<ApiResponse<CartDTO>> getCart(Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success(cartService.getCart(authentication.getName())));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CartDTO>> addToCart(
            Authentication authentication,
            @Valid @RequestBody AddToCartRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Item added to cart", cartService.addToCart(authentication.getName(), request)));
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse<CartDTO>> updateCartItem(
            Authentication authentication,
            @RequestBody Map<String, Object> body) {
        Long cartItemId = Long.valueOf(body.get("cartItemId").toString());
        Integer quantity = Integer.valueOf(body.get("quantity").toString());
        return ResponseEntity.ok(ApiResponse.success("Cart updated", cartService.updateCartItem(authentication.getName(), cartItemId, quantity)));
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<ApiResponse<CartDTO>> removeCartItem(
            Authentication authentication,
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Item removed", cartService.removeCartItem(authentication.getName(), id)));
    }
}
