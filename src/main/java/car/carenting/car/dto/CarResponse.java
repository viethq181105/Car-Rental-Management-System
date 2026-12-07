package car.carenting.car.dto;

import car.carenting.car.entity.Car;
import car.carenting.car.entity.CarStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CarResponse(
        Integer carId,
        String carName,
        Integer carModelYear,
        String color,
        Integer capacity,
        String description,
        LocalDate importDate,
        Integer producerId,
        String producerName,
        BigDecimal rentPrice,
        CarStatus status
) {

    public static CarResponse from(Car car) {
        return new CarResponse(
                car.getCarId(),
                car.getCarName(),
                car.getCarModelYear(),
                car.getColor(),
                car.getCapacity(),
                car.getDescription(),
                car.getImportDate(),
                car.getProducer().getProducerId(),
                car.getProducer().getProducerName(),
                car.getRentPrice(),
                car.getStatus()
        );
    }
}