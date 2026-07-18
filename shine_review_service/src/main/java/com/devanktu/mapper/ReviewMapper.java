package com.devanktu.mapper;

import com.devanktu.domain.Review;
import com.devanktu.dto.ReviewDto;
import com.devanktu.dto.UserDto;

public class ReviewMapper {

    public static ReviewDto toDTO(Review review, UserDto user) {
        ReviewDto reviewDto = new ReviewDto();

        reviewDto.setId(review.getId());
        reviewDto.setReviewText(review.getReviewText());
        reviewDto.setUser(user);
        reviewDto.setRating(review.getRating());
        reviewDto.setCreatedAt(review.getCreatedAt());

        return reviewDto;
    }
}