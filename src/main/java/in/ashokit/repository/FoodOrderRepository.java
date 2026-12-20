package in.ashokit.repository;

import in.ashokit.entity.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrder,Long> {
    List<FoodOrder> findByOrderDateTimeBetween(
            LocalDateTime startDate,
            LocalDateTime endDate
    );

    List<FoodOrder> findByCustomerCustomerId(Long customerId);
}
