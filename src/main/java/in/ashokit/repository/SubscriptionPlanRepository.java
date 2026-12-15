package in.ashokit.repository;

import in.ashokit.entity.SubscriptionPlan;
import in.ashokit.enums.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan,Long> {
    boolean existsBySubscriptionType(SubscriptionType subscriptionType);
}
