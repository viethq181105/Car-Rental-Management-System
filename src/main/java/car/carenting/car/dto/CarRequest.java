package car.carenting.car.dto;

import car.carenting.car.entity.CarStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class CarRequest {

    @NotBlank(message = "Car name is required")
    @Size(max = 200, message = "Car name must not exceed 200 characters")
    private String carName;

    @NotNull(message = "Model year is required")
    @Min(value = 1900, message = "Model year must be at least 1900")
    private Integer carModelYear;

    @NotBlank(message = "Color is required")
    @Size(max = 50, message = "Color must not exceed 50 characters")
    private String color;

    @NotNull(message = "Capacity is required")
    @Positive(message = "Capacity must be greater than 0")
    private Integer capacity;

    @NotBlank(message = "Description is required")
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    @NotNull(message = "Import date is required")
    private LocalDate importDate;

    @NotNull(message = "Producer is required")
    private Integer producerId;

    @NotNull(message = "Rent price is required")
    @DecimalMin(value = "0.0", message = "Rent price must be at least 0")
    private BigDecimal rentPrice;

    @NotNull(message = "Car status is required")
    private CarStatus status;
}