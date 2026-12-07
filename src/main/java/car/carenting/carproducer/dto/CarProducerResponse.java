package car.carenting.carproducer.dto;

import car.carenting.carproducer.entity.CarProducer;

public record CarProducerResponse(
        Integer producerId,
        String producerName,
        String address,
        String country
) {

    public static CarProducerResponse from(CarProducer producer) {
        return new CarProducerResponse(
                producer.getProducerId(),
                producer.getProducerName(),
                producer.getAddress(),
                producer.getCountry()
        );
    }
}
