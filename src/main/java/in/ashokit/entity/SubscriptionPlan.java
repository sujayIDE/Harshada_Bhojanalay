package in.ashokit.entity;

import in.ashokit.enums.SubscriptionType;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "subscription_plan")
@Data
public class SubscriptionPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long planId;

    @Enumerated(EnumType.STRING)
    private SubscriptionType subscriptionType;

    private Integer durationInDays;
    private BigDecimal price;

    private Boolean active;
}
