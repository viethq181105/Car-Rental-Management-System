package car.carenting.customer.dto;

import car.carenting.customer.entity.Customer;

import java.time.LocalDate;

public record CustomerResponse(
        Integer customerId,
        String fullName,
        String mobile,
        LocalDate birthday,
        String identityCard,
        String licenceNumber,
        LocalDate licenceDate,
        Integer accountId,
        String email
) {
    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(
                customer.getCustomerId(),
                customer.getFullName(),
                customer.getMobile(),
                customer.getBirthday(),
                customer.getIdentityCard(),
                customer.getLicenceNumber(),
                customer.getLicenceDate(),
                customer.getAccount().getAccountId(),
                customer.getAccount().getEmail()
        );
    }
}