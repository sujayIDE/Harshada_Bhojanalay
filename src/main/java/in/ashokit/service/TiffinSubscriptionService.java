package in.ashokit.service;

import in.ashokit.entity.Customer;
import in.ashokit.entity.SubscriptionPlan;
import in.ashokit.entity.TiffinSubscription;
import in.ashokit.enums.SubscriptionStatus;
import in.ashokit.exception.*;
import in.ashokit.repository.CustomerRepository;
import in.ashokit.repository.SubscriptionPlanRepository;
import in.ashokit.repository.TiffinSubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TiffinSubscriptionService {

    @Autowired
    private TiffinSubscriptionRepository tiffinSubscriptionRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;


    public TiffinSubscription createTiffinSubscription(Long customerId, Long planId)
    {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotAvailable("Customer does not exist"));
        boolean alreadySubscribed = tiffinSubscriptionRepository.existsByCustomerCustomerIdAndSubscriptionStatus(customerId, SubscriptionStatus.ACTIVE);
        if(alreadySubscribed)
        {
            throw new SubscriptionPlanAlreadyExist("You already have active subscription plan");
        }

        SubscriptionPlan subscriptionPlan = subscriptionPlanRepository.findById(planId).orElseThrow(() -> new SubscriptionPlanNotExist("Subscription plan doesn't exist"));
        if(!subscriptionPlan.getActive())
        {
            throw new SubscriptionPlanDeactivate("Subscription plan doesn't exist");
        }

        TiffinSubscription tiffinSubscription=new TiffinSubscription();
         tiffinSubscription.setSubscriptionType(subscriptionPlan.getSubscriptionType());
         tiffinSubscription.setPrice(subscriptionPlan.getPrice());
         tiffinSubscription.setCustomer(customer);
        tiffinSubscription.setStartDate(LocalDate.now());

        LocalDate endDate=LocalDate.now()
                .plusDays(subscriptionPlan.getDurationInDays());

        tiffinSubscription.setEndDate(endDate);
        tiffinSubscription.setSubscriptionStatus(SubscriptionStatus.ACTIVE);

        return tiffinSubscriptionRepository.save(tiffinSubscription);
    }

    public List<TiffinSubscription> getAllTiffinSubcriptions()
    {
        return tiffinSubscriptionRepository.findAll();
    }

    public TiffinSubscription getTiffinSubscriptionById(Long id)
    {
        return tiffinSubscriptionRepository.findById(id).orElseThrow(() -> new TiffinSubscriptionNotAvailable("Tiffin subscription does not exist"));
    }

    public TiffinSubscription cancelTiffinSubscription(Long id){
        TiffinSubscription tiffinSubscription = tiffinSubscriptionRepository.findById(id).orElseThrow(() -> new TiffinSubscriptionNotAvailable("Tiffin subscription plan doesn't exist"));
        if (tiffinSubscription.getSubscriptionStatus() != SubscriptionStatus.ACTIVE) {
            throw new IllegalArgumentException("Only active subscriptions can be cancelled");
        }

        tiffinSubscription.setSubscriptionStatus(SubscriptionStatus.CANCELLED);

        return tiffinSubscriptionRepository.save(tiffinSubscription);
    }

}
