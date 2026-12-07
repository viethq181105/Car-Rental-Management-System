package car.carenting.car.repository;

import car.carenting.car.entity.Car;
import car.carenting.car.entity.CarStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CarRepository extends JpaRepository<Car, Integer> {

    boolean existsByProducer_ProducerId(Integer producerId);

    List<Car> findByStatusOrderByCarNameAsc(CarStatus status);
}