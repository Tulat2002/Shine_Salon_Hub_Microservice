package com.devanktu.service;

import com.devanktu.domain.Review;
import com.devanktu.dto.ReviewRequest;
import com.devanktu.dto.SalonDto;
import com.devanktu.dto.UserDto;

import java.util.List;

public interface ReviewService {

    Review createReview(ReviewRequest req, UserDto user, SalonDto salon);

    List<Review> getReviewsBySalonId(Long salonId);

    Review updateReview(ReviewRequest req, Long reviewId, Long userId) throws Exception;

    void deleteReview(Long reviewId, Long userId) throws Exception;

}
