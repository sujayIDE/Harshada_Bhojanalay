package in.ashokit.service;

import in.ashokit.repository.TiffinSubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TiffinSubscriptionService {

    @Autowired
    private TiffinSubscriptionRepository tiffinSubscriptionRepository;


}
