
package in.ashokit.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "customer")
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String customerName;
    private String customerEmail;
    private String customerPhone;

    // Office delivery details
    private String deliveryAddress;
    private String officeName;
    private String floorOrDepartment;
    private String deliveryInstructions;

    @JsonIgnore
    private String password;

    @OneToMany(mappedBy = "customer")
    @JsonIgnore
    private List<TiffinSubscription> subscriptions;

    @OneToMany(mappedBy = "customer")
    @JsonIgnore
    private List<FoodOrder> foodOrders;
}
