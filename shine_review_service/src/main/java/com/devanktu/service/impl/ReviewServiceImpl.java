package com.devanktu.service.impl;

import com.devanktu.domain.Review;
import com.devanktu.dto.ReviewRequest;
import com.devanktu.dto.SalonDto;
import com.devanktu.dto.UserDto;
import com.devanktu.repository.ReviewRepository;
import com.devanktu.service.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public Review createReview(ReviewRequest req, UserDto user, SalonDto salon) {
        Review review = new Review();
        review.setReviewText(req.getReviewText());
        review.setRating(req.getRating());
        review.setUserId(user.getId());
        review.setSalonId(salon.getId());
        return this.reviewRepository.save(review);
    }

    @Override
    public List<Review> getReviewsBySalonId(Long salonId) {
        return this.reviewRepository.findBySalonId(salonId);
    }

    private Review getReviewById(Long id) throws Exception {
        return this.reviewRepository.findById(id)
                .orElseThrow(() -> new Exception("Review not found..."));
    }

    @Override
    public Review updateReview(ReviewRequest req, Long reviewId, Long userId) throws Exception {
        Review review = this.getReviewById(reviewId);
        if (!review.getUserId().equals(userId)) {
            throw new Exception("You don't have permission to update this review");
        }
        review.setReviewText(req.getReviewText());
        review.setRating(req.getRating());
        return this.reviewRepository.save(review);
    }

    @Override
    public void deleteReview(Long reviewId, Long userId) throws Exception {
        Review review = this.getReviewById(reviewId);
        if (!review.getUserId().equals(userId)) {
            throw new Exception("You don't have permission to update this review");
        }
        this.reviewRepository.delete(review);
    }
}
