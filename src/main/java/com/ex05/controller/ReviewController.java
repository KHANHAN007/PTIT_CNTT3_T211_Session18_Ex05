package com.ex05.controller;

import com.ex05.dto.CreateReviewRequest;
import com.ex05.entity.Review;
import com.ex05.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // Chỉ CUSTOMER đã mua sản phẩm
    @PostMapping("/api/reviews")
    public ResponseEntity<Review> createReview(
            @Valid @RequestBody CreateReviewRequest request,
            Authentication authentication
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reviewService.createReview(request, authentication));
    }

    // User đăng nhập nào cũng xem được review
    @GetMapping("/api/products/{id}/reviews")
    public ResponseEntity<List<Review>> getReviewsByProduct(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getReviewsByProduct(id));
    }
}