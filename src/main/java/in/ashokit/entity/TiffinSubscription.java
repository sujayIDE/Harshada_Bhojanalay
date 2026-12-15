package in.ashokit.entity;

import in.ashokit.enums.SubscriptionStatus;
import in.ashokit.enums.SubscriptionType;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tiffin_subscription")
@Data
public class TiffinSubscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subscriptionId;

    @Enumerated(EnumType.STRING)
    private SubscriptionType subscriptionType;

    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus subscriptionStatus;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

}
