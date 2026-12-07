package car.carenting.carrental.dto;

import car.carenting.carrental.entity.CarRentalStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class CarRentalRequest {

    @NotNull(message = "Customer is required")
    private Integer customerId;

    @NotNull(message = "Car is required")
    private Integer carId;

    @NotNull(message = "Pickup date is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate pickupDate;

    @NotNull(message = "Return date is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate returnDate;

    @NotNull(message = "Rent price is required")
    @Positive(message = "Rent price must be greater than 0")
    private BigDecimal rentPrice;

    @NotNull(message = "Status is required")
    private CarRentalStatus status;
}