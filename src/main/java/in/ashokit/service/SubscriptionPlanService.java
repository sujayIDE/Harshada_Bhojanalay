package in.ashokit.service;

import in.ashokit.dto.SubscriptionPlanUpdateRequestDTO;
import in.ashokit.entity.SubscriptionPlan;
import in.ashokit.exception.SubscriptionPlanAlreadyExist;
import in.ashokit.exception.SubscriptionPlanNotExist;
import in.ashokit.repository.SubscriptionPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    public SubscriptionPlan createSubscriptionPlan(SubscriptionPlan subscriptionPlan) {

        // 1. Validate subscription type
        if (subscriptionPlan.getSubscriptionType() == null) {
            throw new IllegalArgumentException("Subscription type is required");
        }

        // 2. Check duplicate subscription type
        boolean exists = subscriptionPlanRepository
                .existsBySubscriptionType(subscriptionPlan.getSubscriptionType());

        if (exists) {
            throw new SubscriptionPlanAlreadyExist(
                    "Subscription plan already exists");
        }

        // 3. Validate price
        if (subscriptionPlan.getPrice() == null ||
                subscriptionPlan.getPrice().compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Price must be greater than zero");
        }

        // 4. Validate subscription duration
        int expectedDuration = switch (subscriptionPlan.getSubscriptionType()) {
            case DAILY -> 1;
            case WEEKLY -> 7;
            case MONTHLY -> 30;
        };

        if (subscriptionPlan.getDurationInDays() == null ||
                subscriptionPlan.getDurationInDays() != expectedDuration) {

            throw new IllegalArgumentException(
                    "Invalid duration for subscription type");
        }

        // 5. Set plan active by default
        subscriptionPlan.setActive(true);

        // 6. Save subscription plan
        return subscriptionPlanRepository.save(subscriptionPlan);
    }

    public List<SubscriptionPlan> getAllSubscriptionPlans() {
        return subscriptionPlanRepository.findAll();
    }

    public SubscriptionPlan getSubscriptionPlanById(Long id)
    {
        return subscriptionPlanRepository.findById(id).orElseThrow(() -> new SubscriptionPlanNotExist("Subscription plan does not exist"));
    }

    public SubscriptionPlan updateSubscriptionPlan(Long id, SubscriptionPlanUpdateRequestDTO subscriptionPlanUpdateRequestDTO) {
        SubscriptionPlan subscriptionPlan = subscriptionPlanRepository.findById(id).orElseThrow(() -> new SubscriptionPlanNotExist("Subscription plan is not exist"));
        if (subscriptionPlanUpdateRequestDTO.price() == null || subscriptionPlanUpdateRequestDTO.price().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        subscriptionPlan.setPrice(subscriptionPlanUpdateRequestDTO.price());
        return subscriptionPlanRepository.save(subscriptionPlan);
    }

    public SubscriptionPlan deactivateSubscriptionPlan(Long id) {
        SubscriptionPlan subscriptionPlan = subscriptionPlanRepository.findById(id).orElseThrow(() -> new SubscriptionPlanNotExist("SubscriptionPlan does not exist"));
        subscriptionPlan.setActive(false);
        return subscriptionPlanRepository.save(subscriptionPlan);
    }

    public SubscriptionPlan activateSubscriptionPlan(Long id) {
        SubscriptionPlan subscriptionPlan = subscriptionPlanRepository.findById(id).orElseThrow(() -> new SubscriptionPlanNotExist("SubscriptionPlan does not exist"));
        subscriptionPlan.setActive(true);
        return subscriptionPlanRepository.save(subscriptionPlan);
    }
}
