package car.carenting.customer.service;

import car.carenting.account.entity.Account;
import car.carenting.account.repository.AccountRepository;
import car.carenting.customer.dto.CustomerRequest;
import car.carenting.customer.dto.CustomerResponse;
import car.carenting.customer.entity.Customer;
import car.carenting.customer.repository.CustomerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    @Override
    public List<CustomerResponse> findAll() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::from)
                .toList();
    }

    @Override
    public CustomerResponse findById(Integer id) {
        return CustomerResponse.from(getEntity(id));
    }

    @Override
    public CustomerResponse findByAccountEmail(String email) {
        Customer customer = customerRepository.findByAccount_Email(email)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Customer profile not found for email: " + email
                ));

        return CustomerResponse.from(customer);
    }

    @Override
    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        Account account = getAccount(request.getAccountId());

        if (customerRepository.existsByAccount_AccountId(request.getAccountId())) {
            throw new IllegalArgumentException(
                    "This account is already linked to a customer"
            );
        }

        Customer customer = Customer.builder()
                .fullName(request.getFullName().trim())
                .mobile(request.getMobile().trim())
                .birthday(request.getBirthday())
                .identityCard(request.getIdentityCard().trim())
                .licenceNumber(request.getLicenceNumber().trim())
                .licenceDate(request.getLicenceDate())
                .account(account)
                .build();

        return CustomerResponse.from(customerRepository.save(customer));
    }

    @Override
    @Transactional
    public CustomerResponse update(Integer id, CustomerRequest request) {
        Customer customer = getEntity(id);
        Account account = getAccount(request.getAccountId());

        if (!customer.getAccount().getAccountId().equals(request.getAccountId())
                && customerRepository.existsByAccount_AccountId(request.getAccountId())) {
            throw new IllegalArgumentException(
                    "This account is already linked to another customer"
            );
        }

        customer.setFullName(request.getFullName().trim());
        customer.setMobile(request.getMobile().trim());
        customer.setBirthday(request.getBirthday());
        customer.setIdentityCard(request.getIdentityCard().trim());
        customer.setLicenceNumber(request.getLicenceNumber().trim());
        customer.setLicenceDate(request.getLicenceDate());
        customer.setAccount(account);

        return CustomerResponse.from(customerRepository.save(customer));
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Customer customer = getEntity(id);
        customerRepository.delete(customer);
    }

    private Customer getEntity(Integer id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Customer not found with id: " + id
                ));
    }

    private Account getAccount(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Account not found with id: " + id
                ));
    }
}