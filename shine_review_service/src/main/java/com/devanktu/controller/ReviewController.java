package com.devanktu.controller;

import com.devanktu.client.SalonFeignClient;
import com.devanktu.client.UserFeignClient;
import com.devanktu.domain.Review;
import com.devanktu.dto.*;
import com.devanktu.mapper.ReviewMapper;
import com.devanktu.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final UserFeignClient userFeignClient;
    private final SalonFeignClient salonFeignClient;

    public ReviewController(ReviewService reviewService, UserFeignClient userFeignClient, SalonFeignClient salonFeignClient) {
        this.reviewService = reviewService;
        this.userFeignClient = userFeignClient;
        this.salonFeignClient = salonFeignClient;
    }

    @PostMapping("/salon/{salonId}")
    public ResponseEntity<Review> createReview(@PathVariable Long salonId,
                                               @RequestBody ReviewRequest req,
                                               @RequestHeader("Authorization") String jwt) throws Exception{
        UserDto user = this.userFeignClient.getUserProfile(jwt).getBody();

        SalonDto salon = this.salonFeignClient.getSalonById(salonId).getBody();

        Review review = this.reviewService.createReview(req, user, salon);

        return ResponseEntity.ok(review);
    }

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<List<ReviewDto>> getReviewsBySalonId(@PathVariable Long salonId,
                                                               @RequestHeader("Authorization") String jwt)
            throws Exception{

        SalonDto salon = this.salonFeignClient.getSalonById(salonId).getBody();

        List<Review> reviews = this.reviewService.getReviewsBySalonId(salon.getId());

        List<ReviewDto> reviewDtos = reviews.stream().map((review) -> {
            UserDto user = null;
            try{
                user = userFeignClient.getUserById(review.getUserId()).getBody();
            }catch (Exception e){
                throw new RuntimeException(e);
            }
            return ReviewMapper.toDTO(review, user);
        }).toList();

        return ResponseEntity.ok(reviewDtos);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<Review> updateReview(@PathVariable Long reviewId,
                                                            @RequestBody ReviewRequest req,
                                                            @RequestHeader("Authorization") String jwt)
            throws Exception{

        UserDto user = this.userFeignClient.getUserProfile(jwt).getBody();

        Review reviews = this.reviewService.updateReview(req, reviewId, user.getId());

        return ResponseEntity.ok(reviews);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<ApiResponse> deleteReview(@PathVariable Long reviewId,
                                               @RequestHeader("Authorization") String jwt)
            throws Exception{

        UserDto user = this.userFeignClient.getUserProfile(jwt).getBody();

        this.reviewService.deleteReview(reviewId, user.getId());

        ApiResponse response = new ApiResponse();
        response.setMessage("Review deleted");

        return ResponseEntity.ok(response);
    }

}
