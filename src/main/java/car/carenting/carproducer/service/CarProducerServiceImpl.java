package car.carenting.carproducer.service;


import car.carenting.car.repository.CarRepository;
import car.carenting.carproducer.dto.CarProducerRequest;
import car.carenting.carproducer.dto.CarProducerResponse;
import car.carenting.carproducer.entity.CarProducer;
import car.carenting.carproducer.repository.CarProducerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CarProducerServiceImpl implements CarProducerService {

    private final CarProducerRepository carProducerRepository;
    private final CarRepository carRepository;

    @Override
    public List<CarProducerResponse>  findAll() {
        return carProducerRepository.findAll()
                .stream()
                .map(CarProducerResponse::from)
                .toList();
    }

    @Override
    public CarProducerResponse findById(Integer id) {
        CarProducer producer = getEntity(id);
        return CarProducerResponse.from(producer);
    }

    @Override
    @Transactional
    public CarProducerResponse create(CarProducerRequest request) {
        CarProducer producer = CarProducer.builder()
                .producerName(request.getProducerName().trim())
                .address(request.getAddress().trim())
                .country(request.getCountry().trim())
                .build();

        CarProducer savedProducer = carProducerRepository.save(producer);

        return CarProducerResponse.from(savedProducer);
    }

    @Override
    @Transactional
    public CarProducerResponse update(Integer id,CarProducerRequest request) {
        CarProducer producer = getEntity(id);
        producer.setProducerName(request.getProducerName().trim());
        producer.setAddress(request.getAddress().trim());
        producer.setCountry(request.getCountry().trim());

        CarProducer updatedProducer = carProducerRepository.save(producer);

        return CarProducerResponse.from(updatedProducer);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        CarProducer producer = getEntity(id);

        if (carRepository.existsByProducer_ProducerId(id)) {
            throw new IllegalStateException(
                    "Cannot delete this producer because it is used by existing cars."
            );
        }

        carProducerRepository.delete(producer);
    }

    private CarProducer getEntity(Integer id) {
        return carProducerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car producer not found with id: " + id
                ));
    }
}
