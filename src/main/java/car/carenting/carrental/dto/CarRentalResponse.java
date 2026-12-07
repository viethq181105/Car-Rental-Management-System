package car.carenting.carrental.dto;

import car.carenting.carrental.entity.CarRental;
import car.carenting.carrental.entity.CarRentalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CarRentalResponse(
        Integer carRentId,
        Integer customerId,
        String customerName,
        Integer carId,
        String carName,
        LocalDate pickupDate,
        LocalDate returnDate,
        BigDecimal rentPrice,
        CarRentalStatus status
) {
    public static CarRentalResponse from(CarRental rental) {
        return new CarRentalResponse(
                rental.getCarRentId(),
                rental.getCustomer().getCustomerId(),
                rental.getCustomer().getFullName(),
                rental.getCar().getCarId(),
                rental.getCar().getCarName(),
                rental.getPickupDate(),
                rental.getReturnDate(),
                rental.getRentPrice(),
                rental.getStatus()
        );
    }
}