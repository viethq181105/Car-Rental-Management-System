package car.carenting.customer.service;

import car.carenting.customer.dto.CustomerRequest;
import car.carenting.customer.dto.CustomerResponse;

import java.util.List;

public interface CustomerService {

    List<CustomerResponse> findAll();

    CustomerResponse findById(Integer id);

    CustomerResponse findByAccountEmail(String email);

    CustomerResponse create(CustomerRequest request);

    CustomerResponse update(Integer id, CustomerRequest request);

    void delete(Integer id);
}