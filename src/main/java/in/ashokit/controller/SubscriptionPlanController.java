package in.ashokit.controller;

import in.ashokit.dto.SubscriptionPlanUpdateRequestDTO;
import in.ashokit.entity.SubscriptionPlan;
import in.ashokit.service.SubscriptionPlanService;
import jakarta.validation.Valid;
import org.hibernate.boot.archive.spi.ArchiveEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/subscriptionplan")
public class SubscriptionPlanController {

    @Autowired
    private SubscriptionPlanService subscriptionPlanService;

    @PostMapping("/createSubscriptionPlan")
    public ResponseEntity<SubscriptionPlan> createSubscriptionPlan(@RequestBody SubscriptionPlan subscriptionPlan)
    {
        SubscriptionPlan subscriptionPlan1 = subscriptionPlanService.createSubscriptionPlan(subscriptionPlan);
        return new ResponseEntity<>(subscriptionPlan1, HttpStatus.CREATED);
    }

    @GetMapping("/displayAllSubscription")
    public ResponseEntity<List<SubscriptionPlan>> displayAllSubscriptionPlan()
    {
        List<SubscriptionPlan> allSubscriptionPlans = subscriptionPlanService.getAllSubscriptionPlans();
        return new ResponseEntity<>(allSubscriptionPlans,HttpStatus.OK);

    }

    @GetMapping("/displayAllSubscription/{id}")
    public ResponseEntity<SubscriptionPlan> displaySubscriptionPlanById(@PathVariable Long id)
    {
        SubscriptionPlan allSubscriptionPlans = subscriptionPlanService.getSubscriptionPlanById(id);
        return new ResponseEntity<>(allSubscriptionPlans,HttpStatus.OK);
    }

    @PatchMapping("/updateSubscriptionPlan/{id}")
    public ResponseEntity<SubscriptionPlan> updateSubscriptionPlanWithPrice(@PathVariable Long id, @Valid @RequestBody SubscriptionPlanUpdateRequestDTO subscriptionPlanUpdateRequestDTO)
    {
        SubscriptionPlan updateSubscriptionPlan = subscriptionPlanService.updateSubscriptionPlan(id, subscriptionPlanUpdateRequestDTO);
        return new ResponseEntity<>(updateSubscriptionPlan,HttpStatus.OK);
    }

    @PatchMapping("/deactivateSubscriptionPlan/{id}")
    public ResponseEntity<SubscriptionPlan> deactivateSubscriptionPlan(@PathVariable Long id)
    {
        SubscriptionPlan subscriptionPlan = subscriptionPlanService.deactivateSubscriptionPlan(id);
        return new ResponseEntity<>(subscriptionPlan,HttpStatus.OK);
    }

    @PatchMapping("/activateSubscriptionPlan/{id}")
    public ResponseEntity<SubscriptionPlan> activateSubscriptionPlan(
            @PathVariable Long id) {

        SubscriptionPlan subscriptionPlan =
                subscriptionPlanService.activateSubscriptionPlan(id);

        return new ResponseEntity<>(subscriptionPlan, HttpStatus.OK);
    }

}
