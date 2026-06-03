package com.ex05.service;

import com.ex05.dto.CreateReviewRequest;
import com.ex05.entity.Product;
import com.ex05.entity.Review;
import com.ex05.entity.User;
import com.ex05.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderItemRepository orderItemRepository;

    public Review createReview(CreateReviewRequest request, Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

        boolean hasBought = orderItemRepository.hasUserBoughtProduct(email, request.getProductId());

        if (!hasBought) {
            throw new RuntimeException("Bạn chỉ được đánh giá sản phẩm đã mua và đơn hàng đã COMPLETED");
        }

        Review review = Review.builder()
                .user(user)
                .product(product)
                .rating(request.getRating())
                .comment(request.getComment())
                .createdDate(LocalDateTime.now())
                .build();

        return reviewRepository.save(review);
    }

    public List<Review> getReviewsByProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

        return reviewRepository.findByProduct(product);
    }
}