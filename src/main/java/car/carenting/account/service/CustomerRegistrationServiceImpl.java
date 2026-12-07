package car.carenting.account.service;

import car.carenting.account.dto.CustomerRegistrationRequest;
import car.carenting.account.entity.Account;
import car.carenting.account.entity.AccountRole;
import car.carenting.account.repository.AccountRepository;
import car.carenting.customer.entity.Customer;
import car.carenting.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerRegistrationServiceImpl
        implements CustomerRegistrationService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void register(CustomerRegistrationRequest request) {

        String email = request.getEmail().trim();

        if (accountRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        Account account = Account.builder()
                .accountName(request.getAccountName().trim())
                .email(email)
                .password(passwordEncoder.encode(request.getPassword()))
                .role(AccountRole.CUSTOMER)
                .build();

        accountRepository.save(account);

        Customer customer = Customer.builder()
                .fullName(request.getFullName().trim())
                .mobile(request.getMobile().trim())
                .birthday(request.getBirthday())
                .identityCard(request.getIdentityCard().trim())
                .licenceNumber(request.getLicenceNumber().trim())
                .licenceDate(request.getLicenceDate())
                .account(account)
                .build();

        customerRepository.save(customer);
    }
}