package car.carenting.car.service;

import car.carenting.car.dto.CarRequest;
import car.carenting.car.dto.CarResponse;
import car.carenting.carproducer.dto.CarProducerResponse;

import java.util.List;

public interface CarService {

    List<CarResponse> findAll();

    List<CarProducerResponse> findAllProducers();

    CarResponse findById(Integer id);

    CarResponse create(CarRequest request);

    CarResponse update(Integer id, CarRequest request);

    boolean delete(Integer id);
}