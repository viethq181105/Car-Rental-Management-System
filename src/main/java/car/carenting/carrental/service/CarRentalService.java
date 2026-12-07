package car.carenting.carrental.service;

import car.carenting.carrental.dto.CarRentalRequest;
import car.carenting.carrental.dto.CarRentalResponse;

import java.time.LocalDate;
import java.util.List;

public interface CarRentalService {

    List<CarRentalResponse> findAll();

    CarRentalResponse findById(Integer id);

    CarRentalResponse create(CarRentalRequest request);

    CarRentalResponse update(Integer id, CarRentalRequest request);

    void delete(Integer id);

    List<CarRentalResponse> getRentalReport(
            LocalDate startDate,
            LocalDate endDate
    );
}