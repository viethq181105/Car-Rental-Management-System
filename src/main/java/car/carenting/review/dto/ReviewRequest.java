package car.carenting.review.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewRequest {

    @NotNull(message = "Car rental is required")
    private Integer carRentId;

    @NotNull(message = "Review star is required")
    @Min(value = 1, message = "Review must be at least 1 star")
    @Max(value = 5, message = "Review cannot exceed 5 stars")
    private Integer reviewStar;

    @NotBlank(message = "Comment is required")
    @Size(max = 500, message = "Comment must not exceed 500 characters")
    private String comment;
}