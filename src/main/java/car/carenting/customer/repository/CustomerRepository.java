package car.carenting.customer.repository;

import car.carenting.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    Optional<Customer> findByAccount_AccountId(Integer accountId);

    boolean existsByAccount_AccountId(Integer accountId);

    Optional<Customer> findByAccount_Email(String email);

    Optional<Customer> findFirstByAccount_EmailOrderByCustomerIdAsc(String email);
}