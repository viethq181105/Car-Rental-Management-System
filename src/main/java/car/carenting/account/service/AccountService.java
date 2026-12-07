package car.carenting.account.service;

import car.carenting.account.dto.AccountRequest;
import car.carenting.account.entity.Account;

import java.util.Optional;

public interface AccountService {

    Optional<Account> findByEmail(String email);

    boolean existsByEmail(String email);

    Account createCustomerAccount(AccountRequest request);
}