package in.ashokit.repository;

import in.ashokit.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    boolean existsByCustomerEmail(String Email);

    Optional<Customer> findByCustomerEmail(String email);
}
