package car.carenting.account.service;

import car.carenting.account.dto.CustomerRegistrationRequest;

public interface CustomerRegistrationService {
    void register(CustomerRegistrationRequest request);
}