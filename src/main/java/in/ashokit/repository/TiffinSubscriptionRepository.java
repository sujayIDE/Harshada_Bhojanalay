package in.ashokit.repository;

import in.ashokit.entity.TiffinSubscription;
import in.ashokit.enums.SubscriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiffinSubscriptionRepository extends JpaRepository<TiffinSubscription,Long> {
    boolean existsByCustomerCustomerIdAndSubscriptionStatus(
            Long customerId,
            SubscriptionStatus subscriptionStatus
    );
}
