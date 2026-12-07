package car.carenting.carrental.service;

import car.carenting.car.entity.Car;
import car.carenting.car.repository.CarRepository;
import car.carenting.carrental.dto.CarRentalRequest;
import car.carenting.carrental.dto.CarRentalResponse;
import car.carenting.carrental.entity.CarRental;
import car.carenting.carrental.repository.CarRentalRepository;
import car.carenting.customer.entity.Customer;
import car.carenting.customer.repository.CustomerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CarRentalServiceImpl implements CarRentalService {

    private final CarRentalRepository carRentalRepository;
    private final CarRepository carRepository;
    private final CustomerRepository customerRepository;

    @Override
    public List<CarRentalResponse> findAll() {
        return carRentalRepository.findAll()
                .stream()
                .map(CarRentalResponse::from)
                .toList();
    }

    @Override
    public CarRentalResponse findById(Integer id) {
        return CarRentalResponse.from(getEntity(id));
    }

    @Override
    @Transactional
    public CarRentalResponse create(CarRentalRequest request) {
        validateDates(request);

        CarRental rental = CarRental.builder()
                .customer(getCustomer(request.getCustomerId()))
                .car(getCar(request.getCarId()))
                .pickupDate(request.getPickupDate())
                .returnDate(request.getReturnDate())
                .rentPrice(request.getRentPrice())
                .status(request.getStatus())
                .build();

        return CarRentalResponse.from(carRentalRepository.save(rental));
    }

    @Override
    @Transactional
    public CarRentalResponse update(Integer id, CarRentalRequest request) {
        validateDates(request);

        CarRental rental = getEntity(id);

        rental.setCustomer(getCustomer(request.getCustomerId()));
        rental.setCar(getCar(request.getCarId()));
        rental.setPickupDate(request.getPickupDate());
        rental.setReturnDate(request.getReturnDate());
        rental.setRentPrice(request.getRentPrice());
        rental.setStatus(request.getStatus());

        return CarRentalResponse.from(carRentalRepository.save(rental));
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        CarRental rental = getEntity(id);
        carRentalRepository.delete(rental);
    }

    @Override
    public List<CarRentalResponse> getRentalReport(
            LocalDate startDate,
            LocalDate endDate
    ) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are required");
        }

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must not be before start date");
        }

        return carRentalRepository
                .findByPickupDateBetweenOrderByPickupDateDesc(startDate, endDate)
                .stream()
                .map(CarRentalResponse::from)
                .toList();
    }

    private void validateDates(CarRentalRequest request) {
        if (request.getPickupDate() != null
                && request.getReturnDate() != null
                && !request.getReturnDate().isAfter(request.getPickupDate())) {
            throw new IllegalArgumentException(
                    "Return date must be after pickup date"
            );
        }
    }

    private CarRental getEntity(Integer id) {
        return carRentalRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car rental not found with id: " + id
                ));
    }

    private Customer getCustomer(Integer id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Customer not found with id: " + id
                ));
    }

    private Car getCar(Integer id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car not found with id: " + id
                ));
    }
}