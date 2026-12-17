package in.ashokit.controller;

import in.ashokit.entity.TiffinSubscription;
import in.ashokit.service.TiffinSubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tiffinSubscription")
public class TiffinSubscriptionController {

    @Autowired
    private TiffinSubscriptionService tiffinSubscriptionService;

    @PostMapping("/saveSubscription/{customerId}/{planId}")
    public ResponseEntity<TiffinSubscription> saveSubscription(@PathVariable Long customerId,@PathVariable Long planId)
    {
        TiffinSubscription tiffinSubscription = tiffinSubscriptionService.createTiffinSubscription(customerId, planId);
        return new ResponseEntity<>(tiffinSubscription, HttpStatus.OK);
    }

    @GetMapping("/displayAllTiffinSubscription")
    public ResponseEntity<List<TiffinSubscription>> displayAllTiffinSubscription()
    {
        List<TiffinSubscription> allTiffinSubcriptions = tiffinSubscriptionService.getAllTiffinSubcriptions();
        return new ResponseEntity<>(allTiffinSubcriptions,HttpStatus.OK);
    }

    @GetMapping("/displayTiffinSubscription/{id}")
    public ResponseEntity<TiffinSubscription> displayTiffinSubscriptionById(@PathVariable Long id)
    {
        TiffinSubscription tiffinSubscriptionById = tiffinSubscriptionService.getTiffinSubscriptionById(id);
        return new ResponseEntity<>(tiffinSubscriptionById,HttpStatus.OK);
    }

    @PutMapping("/cancelSubscription/{id}")
    public ResponseEntity<TiffinSubscription> cancelSubscription(@PathVariable Long id) {
        TiffinSubscription subscription = tiffinSubscriptionService.cancelTiffinSubscription(id);
        return new ResponseEntity<>(subscription, HttpStatus.OK);
    }

}

