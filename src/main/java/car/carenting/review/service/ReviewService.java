package car.carenting.review.service;

import car.carenting.review.dto.ReviewRequest;
import car.carenting.review.dto.ReviewResponse;

import java.util.List;

public interface ReviewService {

    List<ReviewResponse> findAll();

    ReviewResponse findById(Integer id);

    ReviewResponse create(ReviewRequest request);

    ReviewResponse update(Integer id, ReviewRequest request);

    void delete(Integer id);
}