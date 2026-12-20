package in.ashokit.entity;

import in.ashokit.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "food_order")
@Data
public class FoodOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private LocalDateTime orderDateTime;
    private BigDecimal totalAmount;
    private String deliveryAddress;
    private String officeName;
    private String floorOrDepartment;
    private String deliveryInstructions;

    @Enumerated(value = EnumType.STRING)
    private OrderStatus orderStatus;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "foodOrder", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

}
