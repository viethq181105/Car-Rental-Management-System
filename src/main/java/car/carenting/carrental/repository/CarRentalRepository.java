package car.carenting.carrental.repository;

import car.carenting.carrental.entity.CarRental;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import car.carenting.carrental.entity.CarRentalStatus;

public interface CarRentalRepository extends JpaRepository<CarRental, Integer> {

    boolean existsByCar_CarId(Integer carId);

    List<CarRental> findByCustomer_Account_EmailOrderByPickupDateDesc(String email);

    List<CarRental> findByCustomer_CustomerIdOrderByPickupDateDesc(Integer customerId);

    List<CarRental> findByPickupDateBetweenOrderByPickupDateDesc(
            LocalDate startDate,
            LocalDate endDate
    );
}