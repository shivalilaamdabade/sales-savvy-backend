package com.salessavy.service;

import com.salessavy.dto.AddToCartRequest;
import com.salessavy.dto.WishlistDTO;
import com.salessavy.entity.Product;
import com.salessavy.entity.User;
import com.salessavy.entity.Wishlist;
import com.salessavy.exception.ResourceNotFoundException;
import com.salessavy.repository.ProductRepository;
import com.salessavy.repository.UserRepository;
import com.salessavy.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WishlistService {

    private final WishlistRepository wishlistRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartService cartService;

    public List<WishlistDTO> getWishlist(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return wishlistRepository.findByUserId(user.getId()).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public WishlistDTO toggleWishlist(String email, Long productId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Optional<Wishlist> existing = wishlistRepository.findByUserIdAndProductId(user.getId(), productId);

        if (existing.isPresent()) {
            wishlistRepository.delete(existing.get());
            return null;
        } else {
            Wishlist wishlist = Wishlist.builder()
                    .user(user)
                    .product(product)
                    .build();
            wishlist = wishlistRepository.save(wishlist);
            return toDTO(wishlist);
        }
    }

    @Transactional
    public void moveAllToCart(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<Wishlist> items = wishlistRepository.findByUserId(user.getId());
        for (Wishlist item : items) {
            cartService.addToCart(email, AddToCartRequest.builder()
                    .productId(item.getProduct().getId())
                    .quantity(1)
                    .build());
            wishlistRepository.delete(item);
        }
    }

    public void removeFromWishlist(String email, Long wishlistId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Wishlist wishlist = wishlistRepository.findById(wishlistId)
                .orElseThrow(() -> new ResourceNotFoundException("Wishlist item not found"));

        if (!wishlist.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized to remove this item");
        }

        wishlistRepository.delete(wishlist);
    }

    public boolean isInWishlist(String email, Long productId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return wishlistRepository.existsByUserIdAndProductId(user.getId(), productId);
    }

    private WishlistDTO toDTO(Wishlist wishlist) {
        Product product = wishlist.getProduct();
        return WishlistDTO.builder()
                .id(wishlist.getId())
                .productId(product.getId())
                .productName(product.getName())
                .productImage(product.getImageUrl())
                .productPrice(product.getPrice())
                .avgRating(product.getAvgRating())
                .stock(product.getStock())
                .build();
    }
}
