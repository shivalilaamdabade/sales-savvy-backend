package com.salessavy.service;

import com.salessavy.dto.ReviewDTO;
import com.salessavy.dto.ReviewRequest;
import com.salessavy.entity.Product;
import com.salessavy.entity.Review;
import com.salessavy.entity.User;
import com.salessavy.exception.BadRequestException;
import com.salessavy.exception.ResourceNotFoundException;
import com.salessavy.repository.ProductRepository;
import com.salessavy.repository.ReviewRepository;
import com.salessavy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public List<ReviewDTO> getProductReviews(Long productId) {
        return reviewRepository.findByProductIdOrderByCreatedAtDesc(productId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ReviewDTO addReview(String email, ReviewRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Review existing = reviewRepository.findByProductIdAndUserId(request.getProductId(), user.getId())
                .orElse(null);

        Review review;
        if (existing != null) {
            existing.setRating(request.getRating());
            existing.setComment(request.getComment());
            review = reviewRepository.save(existing);
        } else {
            review = Review.builder()
                    .user(user)
                    .product(product)
                    .rating(request.getRating())
                    .comment(request.getComment())
                    .build();
            review = reviewRepository.save(review);
        }

        Double avgRating = reviewRepository.getAverageRatingByProductId(product.getId());
        product.setAvgRating(avgRating != null ? avgRating : 0.0);
        productRepository.save(product);

        return toDTO(review);
    }

    private ReviewDTO toDTO(Review review) {
        return ReviewDTO.builder()
                .id(review.getId())
                .productId(review.getProduct().getId())
                .userId(review.getUser().getId())
                .userName(review.getUser().getName())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
