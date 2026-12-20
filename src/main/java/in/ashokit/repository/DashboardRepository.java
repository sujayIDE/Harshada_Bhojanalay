
package in.ashokit.repository;

import in.ashokit.entity.Customer;
import in.ashokit.entity.FoodOrder;
import in.ashokit.entity.TiffinSubscription;
import in.ashokit.enums.OrderStatus;
import in.ashokit.enums.SubscriptionStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Repository
public interface DashboardRepository
        extends JpaRepository<FoodOrder, Long> {

    // 1. Get total registered customers
    @Query("SELECT COUNT(c) FROM Customer c")
    Long getTotalCustomers();

    // 2. Get total active subscriptions
    @Query("""
           SELECT COUNT(s)
           FROM TiffinSubscription s
           WHERE s.subscriptionStatus = :status
           """)
    Long getActiveSubscriptions(
            @Param("status") SubscriptionStatus status
    );

    // 3. Get today's total orders
    @Query("""
           SELECT COUNT(f)
           FROM FoodOrder f
           WHERE f.orderDateTime BETWEEN :startDate AND :endDate
           """)
    Long getTodayOrders(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    // 4. Get pending orders
    @Query("""
       SELECT COUNT(f)
       FROM FoodOrder f
       WHERE f.orderStatus NOT IN (:delivered, :cancelled)
       """)
    Long getPendingOrders(
            @Param("delivered") OrderStatus delivered,
            @Param("cancelled") OrderStatus cancelled
    );

    // 5. Get delivered orders
    @Query("""
           SELECT COUNT(f)
           FROM FoodOrder f
           WHERE f.orderStatus = :status
           """)
    Long getDeliveredOrders(
            @Param("status") OrderStatus status
    );

    // 6. Calculate today's delivered revenue
    @Query("""
           SELECT COALESCE(SUM(f.totalAmount), 0)
           FROM FoodOrder f
           WHERE f.orderDateTime BETWEEN :startDate AND :endDate
           AND f.orderStatus = :status
           """)
    BigDecimal getTodayRevenue(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            @Param("status") OrderStatus status
    );
}
