package car.carenting.car.service;

import car.carenting.car.dto.CarRequest;
import car.carenting.car.dto.CarResponse;
import car.carenting.car.entity.Car;
import car.carenting.car.entity.CarStatus;
import car.carenting.carproducer.dto.CarProducerResponse;
import car.carenting.carproducer.entity.CarProducer;
import car.carenting.car.repository.CarRepository;
import car.carenting.car.service.CarService;
import car.carenting.carrental.repository.CarRentalRepository;
import car.carenting.carproducer.repository.CarProducerRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;
    private final CarProducerRepository carProducerRepository;
    private final CarRentalRepository carRentalRepository;

    @Override
    public List<CarResponse> findAll() {
        return carRepository.findAll()
                .stream()
                .map(CarResponse::from)
                .toList();
    }

    @Override
    public List<CarProducerResponse> findAllProducers() {
        return carProducerRepository.findAll()
                .stream()
                .map(CarProducerResponse::from)
                .toList();
    }

    @Override
    public CarResponse findById(Integer id) {
        Car car = getEntity(id);
        return CarResponse.from(car);
    }

    @Override
    @Transactional
    public CarResponse create(CarRequest request) {
        CarProducer producer = getProducer(request.getProducerId());

        Car car = Car.builder()
                .carName(request.getCarName().trim())
                .carModelYear(request.getCarModelYear())
                .color(request.getColor().trim())
                .capacity(request.getCapacity())
                .description(request.getDescription().trim())
                .importDate(request.getImportDate())
                .producer(producer)
                .rentPrice(request.getRentPrice())
                .status(request.getStatus())
                .build();

        Car savedCar = carRepository.save(car);

        return CarResponse.from(savedCar);
    }

    @Override
    @Transactional
    public CarResponse update(Integer id, CarRequest request) {
        Car car = getEntity(id);
        CarProducer producer = getProducer(request.getProducerId());

        car.setCarName(request.getCarName().trim());
        car.setCarModelYear(request.getCarModelYear());
        car.setColor(request.getColor().trim());
        car.setCapacity(request.getCapacity());
        car.setDescription(request.getDescription().trim());
        car.setImportDate(request.getImportDate());
        car.setProducer(producer);
        car.setRentPrice(request.getRentPrice());
        car.setStatus(request.getStatus());

        Car updatedCar = carRepository.save(car);

        return CarResponse.from(updatedCar);
    }

    @Override
    @Transactional
    public boolean delete(Integer id) {
        Car car = getEntity(id);

        boolean hasRentalHistory = carRentalRepository.existsByCar_CarId(id);

        if (hasRentalHistory) {
            car.setStatus(CarStatus.RENTED);
            carRepository.save(car);
            return false;
        }

        carRepository.delete(car);
        return true;
    }

    private Car getEntity(Integer id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car not found with id: " + id
                ));
    }

    private CarProducer getProducer(Integer producerId) {
        return carProducerRepository.findById(producerId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car producer not found with id: " + producerId
                ));
    }
}