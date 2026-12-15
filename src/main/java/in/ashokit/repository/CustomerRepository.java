package in.ashokit.repository;

import in.ashokit.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    boolean existsByCustomerEmail(String Email);
}
