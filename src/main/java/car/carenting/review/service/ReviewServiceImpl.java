package car.carenting.review.service;

import car.carenting.carrental.entity.CarRental;
import car.carenting.carrental.repository.CarRentalRepository;
import car.carenting.review.dto.ReviewRequest;
import car.carenting.review.dto.ReviewResponse;
import car.carenting.review.entity.Review;
import car.carenting.review.repository.ReviewRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CarRentalRepository carRentalRepository;

    @Override
    public List<ReviewResponse> findAll() {
        return reviewRepository.findAll()
                .stream()
                .map(ReviewResponse::from)
                .toList();
    }

    @Override
    public ReviewResponse findById(Integer id) {
        return ReviewResponse.from(getEntity(id));
    }

    @Override
    @Transactional
    public ReviewResponse create(ReviewRequest request) {
        CarRental carRental = getCarRental(request.getCarRentId());

        Review review = Review.builder()
                .carRental(carRental)
                .reviewStar(request.getReviewStar())
                .comment(request.getComment().trim())
                .build();

        return ReviewResponse.from(reviewRepository.save(review));
    }

    @Override
    @Transactional
    public ReviewResponse update(Integer id, ReviewRequest request) {
        Review review = getEntity(id);
        CarRental carRental = getCarRental(request.getCarRentId());

        review.setCarRental(carRental);
        review.setReviewStar(request.getReviewStar());
        review.setComment(request.getComment().trim());

        return ReviewResponse.from(reviewRepository.save(review));
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        reviewRepository.delete(getEntity(id));
    }

    private Review getEntity(Integer id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Review not found with id: " + id
                ));
    }

    private CarRental getCarRental(Integer id) {
        return carRentalRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car rental not found with id: " + id
                ));
    }
}