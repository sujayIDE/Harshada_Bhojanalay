package in.ashokit.service;

import in.ashokit.entity.Customer;
import in.ashokit.entity.FoodMenu;
import in.ashokit.entity.FoodOrder;
import in.ashokit.entity.OrderItem;
import in.ashokit.enums.OrderStatus;
import in.ashokit.exception.CustomerNotAvailable;
import in.ashokit.exception.FoodMenuNotAvailable;
import in.ashokit.exception.OrderNotAvailable;
import in.ashokit.repository.CustomerRepository;
import in.ashokit.repository.FoodMenuRepository;
import in.ashokit.repository.FoodOrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class
FoodOrderService {

    @Autowired
    private FoodOrderRepository foodOrderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private FoodMenuRepository foodMenuRepository;

    @Autowired
    private WhatsAppService whatsAppService;

    // Create Food Order
    public FoodOrder createFoodOrder(FoodOrder foodOrder) {

        // 1. Find customer
        Long customerId = foodOrder.getCustomer().getCustomerId();

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotAvailable("Customer not available"));

        // 2. Get order items
        List<OrderItem> orderItems = foodOrder.getOrderItems();

        if (orderItems == null || orderItems.isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one food item"
            );
        }

        // 3. Initialize total amount
        BigDecimal totalAmount = BigDecimal.ZERO;

        // 4. Process each order item
        for (OrderItem orderItem : orderItems) {

            // Get food ID
            Long foodId = orderItem.getFoodMenu().getFoodId();

            // Find actual food menu
            FoodMenu foodMenu = foodMenuRepository.findById(foodId)
                    .orElseThrow(() ->
                            new FoodMenuNotAvailable(
                                    "Food menu is not available"
                            ));

            // Check food availability
            if (!Boolean.TRUE.equals(foodMenu.getAvailable())) {
                throw new IllegalArgumentException(
                        "Food is currently unavailable"
                );
            }

            // Validate quantity
            Integer quantity = orderItem.getQuantity();

            if (quantity == null || quantity <= 0) {
                throw new IllegalArgumentException(
                        "Quantity must be greater than zero"
                );
            }

            // Validate food price
            if (foodMenu.getPrice() == null || foodMenu.getPrice() <= 0) {
                throw new IllegalArgumentException(
                        "Food price must be greater than zero"
                );
            }

            // Get actual food price from database
            BigDecimal price = BigDecimal.valueOf(foodMenu.getPrice());

            // Calculate individual item amount
            BigDecimal itemTotal =
                    price.multiply(BigDecimal.valueOf(quantity));

            // Set relationships and price snapshot
            orderItem.setFoodMenu(foodMenu);
            orderItem.setFoodOrder(foodOrder);
            orderItem.setPrice(price);

            // Add item amount to order total
            totalAmount = totalAmount.add(itemTotal);
        }

        // 5. Set customer and delivery details
        foodOrder.setCustomer(customer);

        // Copy customer's default delivery details into this order
        foodOrder.setDeliveryAddress(customer.getDeliveryAddress());
        foodOrder.setOfficeName(customer.getOfficeName());
        foodOrder.setFloorOrDepartment(
                customer.getFloorOrDepartment()
        );
        foodOrder.setDeliveryInstructions(
                customer.getDeliveryInstructions()
        );

        // 6. Set order details
        foodOrder.setOrderDateTime(LocalDateTime.now());
        foodOrder.setOrderStatus(OrderStatus.PLACED);
        foodOrder.setTotalAmount(totalAmount);

        // 7. Save complete order with order items
        FoodOrder savedOrder = foodOrderRepository.save(foodOrder);

        // 8. Get customer details
        String customerName = customer.getCustomerName();
        String phoneNumber = customer.getCustomerPhone();

        // 9. Prepare WhatsApp confirmation message
        String message = "Hello " + customerName
                + "! Your order has been placed successfully. "
                + "Your Order ID is " + savedOrder.getOrderId()
                + ". Total Amount: Rs. " + savedOrder.getTotalAmount()
                + ". Thank you for choosing Harshada Bhojanalay!";

        // 10. Send WhatsApp notification
        try {
            whatsAppService.sendMessage(phoneNumber, message);
        } catch (Exception e) {
            System.err.println(
                    "WhatsApp order confirmation failed: " + e.getMessage());
        }

        return savedOrder;
    }

    // Get All Food Orders
    public List<FoodOrder> getAllFoodOrders() {
        return foodOrderRepository.findAll();
    }

    // Get Food Order By ID
    public FoodOrder getFoodOrderById(Long orderId) {

        return foodOrderRepository.findById(orderId)
                .orElseThrow(() ->
                        new OrderNotAvailable(
                                "Order is not available with this id"
                        ));
    }

    // Get Today's Food Orders
    public List<FoodOrder> getTodayFoodOrders() {

        LocalDate today = LocalDate.now();

        LocalDateTime startDate = today.atStartOfDay();
        LocalDateTime endDate = today.atTime(LocalTime.MAX);

        return foodOrderRepository.findByOrderDateTimeBetween(
                startDate,
                endDate
        );
    }

    // Get Food Orders By Customer ID
    public List<FoodOrder> getFoodOrdersByCustomerId(Long customerId) {

        customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotAvailable("Customer not available"));

        return foodOrderRepository.findByCustomerCustomerId(customerId);
    }

    // Mark Order As Delivered
    public FoodOrder markOrderAsDelivered(Long orderId) {

        FoodOrder foodOrder = foodOrderRepository.findById(orderId)
                .orElseThrow(() ->
                        new OrderNotAvailable("Order not available"));

        if (foodOrder.getOrderStatus() == OrderStatus.DELIVERED) {
            throw new IllegalArgumentException(
                    "This order is already delivered");
        }

        // 1. Update delivery status
        foodOrder.setOrderStatus(OrderStatus.DELIVERED);

        // 2. Save order first
        FoodOrder savedOrder = foodOrderRepository.save(foodOrder);

        // 3. Get customer details
        Customer customer = savedOrder.getCustomer();

        String customerName = customer.getCustomerName();
        String phoneNumber = customer.getCustomerPhone();

        // 4. Prepare WhatsApp delivery message
        String message = "Hello " + customerName
                + "! Your tiffin has been delivered successfully "
                + "to your office reception. Please collect it. "
                + "Thank you for choosing Harshada Bhojanalay!";

        // 5. Send WhatsApp notification
        try {
            whatsAppService.sendMessage(phoneNumber, message);
        } catch (Exception e) {
            System.err.println(
                    "WhatsApp notification failed: " + e.getMessage());
        }

        return savedOrder;
    }
}
