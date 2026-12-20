package in.ashokit.controller;

import in.ashokit.entity.FoodOrder;
import in.ashokit.service.FoodOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foodOrder")
public class FoodOrderController {

    @Autowired
    private FoodOrderService foodOrderService;

    @PostMapping("/createOrder")
    public ResponseEntity<FoodOrder> createOrder(@RequestBody FoodOrder foodOrder)
    {
        FoodOrder order = foodOrderService.createFoodOrder(foodOrder);
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    @GetMapping("/displayAllOrders")
    public ResponseEntity<List<FoodOrder>> displayAllfoodOrders()
    {
        List<FoodOrder> allFoodOrders = foodOrderService.getAllFoodOrders();
        return new ResponseEntity<>(allFoodOrders,HttpStatus.OK);
    }

    @GetMapping("/displayFoodOrders/{id}")
    public ResponseEntity<FoodOrder> displayFoodOrdersById(@PathVariable Long id)
    {
        FoodOrder foodOrder = foodOrderService.getFoodOrderById(id);
        return new ResponseEntity<>(foodOrder,HttpStatus.OK);
    }

    @GetMapping("/todayOrders")
    public ResponseEntity<List<FoodOrder>> getTodayFoodOrders() {

        List<FoodOrder> orders = foodOrderService.getTodayFoodOrders();

        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<FoodOrder>> getFoodOrdersByCustomerId(
            @PathVariable Long customerId) {

        List<FoodOrder> orders =
                foodOrderService.getFoodOrdersByCustomerId(customerId);

        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    @PutMapping("/markDelivered/{orderId}")
    public ResponseEntity<FoodOrder> markOrderAsDelivered(
            @PathVariable Long orderId) {

        FoodOrder foodOrder =
                foodOrderService.markOrderAsDelivered(orderId);

        return new ResponseEntity<>(foodOrder, HttpStatus.OK);
    }
}
