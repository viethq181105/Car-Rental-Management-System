package car.carenting.carproducer.service;

import car.carenting.carproducer.dto.CarProducerRequest;
import car.carenting.carproducer.dto.CarProducerResponse;
import car.carenting.carproducer.entity.CarProducer;

import java.util.List;

public interface CarProducerService {
    List<CarProducerResponse> findAll();

    CarProducerResponse findById(Integer id);

    CarProducerResponse create(CarProducerRequest request);

    CarProducerResponse update(Integer id, CarProducerRequest request);

    void delete(Integer id);
}
