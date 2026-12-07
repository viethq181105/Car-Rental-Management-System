package car.carenting.review.dto;

import car.carenting.review.entity.Review;

public record ReviewResponse(
        Integer id,
        Integer carRentId,
        String customerName,
        String carName,
        Integer reviewStar,
        String comment
) {
    public static ReviewResponse from(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getCarRental().getCarRentId(),
                review.getCarRental().getCustomer().getFullName(),
                review.getCarRental().getCar().getCarName(),
                review.getReviewStar(),
                review.getComment()
        );
    }
}