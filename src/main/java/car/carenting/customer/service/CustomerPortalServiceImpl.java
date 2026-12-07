package car.carenting.customer.service;

import car.carenting.car.dto.CarResponse;
import car.carenting.car.entity.Car;
import car.carenting.car.entity.CarStatus;
import car.carenting.car.repository.CarRepository;
import car.carenting.carrental.dto.CarRentalResponse;
import car.carenting.carrental.entity.CarRental;
import car.carenting.carrental.entity.CarRentalStatus;
import car.carenting.carrental.repository.CarRentalRepository;
import car.carenting.customer.dto.CustomerProfileRequest;
import car.carenting.customer.dto.CustomerResponse;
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
public class CustomerPortalServiceImpl implements CustomerPortalService {

    private final CustomerRepository customerRepository;
    private final CarRepository carRepository;
    private final CarRentalRepository carRentalRepository;

    @Override
    public CustomerResponse getProfile(String email) {
        return CustomerResponse.from(getCustomer(email));
    }

    @Override
    @Transactional
    public CustomerResponse updateProfile(String email, CustomerProfileRequest request) {
        validateProfileDates(request.getBirthday(), request.getLicenceDate());

        Customer customer = getCustomer(email);
        customer.setFullName(request.getFullName().trim());
        customer.setMobile(request.getMobile().trim());
        customer.setBirthday(request.getBirthday());
        customer.setIdentityCard(request.getIdentityCard().trim());
        customer.setLicenceNumber(request.getLicenceNumber().trim());
        customer.setLicenceDate(request.getLicenceDate());

        return CustomerResponse.from(customerRepository.save(customer));
    }

    @Override
    public List<CarResponse> getAvailableCars() {
        return carRepository.findByStatusOrderByCarNameAsc(CarStatus.AVAILABLE)
                .stream().map(CarResponse::from).toList();
    }

    @Override
    public CarResponse getAvailableCar(Integer carId) {
        Car car = carRepository.findById(carId)
                .filter(item -> item.getStatus() == CarStatus.AVAILABLE)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Available car not found with id: " + carId));
        return CarResponse.from(car);
    }

    @Override
    public List<CarRentalResponse> getRentalHistory(String email) {
        return carRentalRepository.findByCustomer_Account_EmailOrderByPickupDateDesc(email)
                .stream().map(CarRentalResponse::from).toList();
    }

    @Override
    @Transactional
    public void createRental(String email, List<Integer> carIds,
                             LocalDate pickupDate, LocalDate returnDate) {
        if (carIds == null || carIds.isEmpty()) {
            throw new IllegalArgumentException("Please select at least one car");
        }
        if (carIds.stream().distinct().count() != carIds.size()) {
            throw new IllegalArgumentException("Duplicate car selection is not allowed");
        }
        if (pickupDate == null || returnDate == null || !returnDate.isAfter(pickupDate)) {
            throw new IllegalArgumentException("Return date must be after pickup date");
        }

        Customer customer = getCustomer(email);
        List<Car> cars = carIds.stream().map(id -> carRepository.findById(id)
                .filter(car -> car.getStatus() == CarStatus.AVAILABLE)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Car " + id + " is not available"))).toList();

        for (Car car : cars) {
            CarRental rental = CarRental.builder()
                    .customer(customer)
                    .car(car)
                    .pickupDate(pickupDate)
                    .returnDate(returnDate)
                    .rentPrice(car.getRentPrice())
                    .status(CarRentalStatus.ACTIVE)
                    .build();
            carRentalRepository.save(rental);
            car.setStatus(CarStatus.RENTED);
        }
    }

    private Customer getCustomer(String email) {
        return customerRepository.findFirstByAccount_EmailOrderByCustomerIdAsc(email)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Customer profile not found for email: " + email));
    }

    private void validateProfileDates(LocalDate birthday, LocalDate licenceDate) {
        LocalDate today = LocalDate.now();
        if (birthday == null || birthday.isAfter(today)) {
            throw new IllegalArgumentException("Birthday must not be in the future");
        }
        if (licenceDate == null || licenceDate.isAfter(today)) {
            throw new IllegalArgumentException("Licence date must not be in the future");
        }
        if (licenceDate.isBefore(birthday)) {
            throw new IllegalArgumentException("Licence date must not be before birthday");
        }
    }
}
