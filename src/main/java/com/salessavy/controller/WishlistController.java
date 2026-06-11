package com.salessavy.controller;

import com.salessavy.dto.*;
import com.salessavy.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<WishlistDTO>>> getWishlist(Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success(wishlistService.getWishlist(authentication.getName())));
    }

    @PostMapping("/toggle/{productId}")
    public ResponseEntity<ApiResponse<WishlistDTO>> toggleWishlist(
            Authentication authentication,
            @PathVariable Long productId) {
        WishlistDTO result = wishlistService.toggleWishlist(authentication.getName(), productId);
        String message = result != null ? "Added to wishlist" : "Removed from wishlist";
        return ResponseEntity.ok(ApiResponse.success(message, result));
    }

    @PostMapping("/move-to-cart")
    public ResponseEntity<ApiResponse<Void>> moveAllToCart(Authentication authentication) {
        wishlistService.moveAllToCart(authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("All wishlist items moved to cart", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> removeFromWishlist(
            Authentication authentication,
            @PathVariable Long id) {
        wishlistService.removeFromWishlist(authentication.getName(), id);
        return ResponseEntity.ok(ApiResponse.success("Removed from wishlist", null));
    }
}
