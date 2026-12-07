package car.carenting.customer.service;

import car.carenting.car.dto.CarResponse;
import car.carenting.carrental.dto.CarRentalResponse;
import car.carenting.customer.dto.CustomerProfileRequest;
import car.carenting.customer.dto.CustomerResponse;

import java.time.LocalDate;
import java.util.List;

public interface CustomerPortalService {
    CustomerResponse getProfile(String email);
    CustomerResponse updateProfile(String email, CustomerProfileRequest request);
    List<CarResponse> getAvailableCars();
    CarResponse getAvailableCar(Integer carId);
    List<CarRentalResponse> getRentalHistory(String email);
    void createRental(String email, List<Integer> carIds,
                      LocalDate pickupDate, LocalDate returnDate);
}
