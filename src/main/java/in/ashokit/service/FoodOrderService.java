package in.ashokit.service;

import in.ashokit.entity.FoodOrder;
import in.ashokit.exception.OrderNotAvailable;
import in.ashokit.repository.FoodOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodOrderService {

    @Autowired
    private FoodOrderRepository foodOrderRepository;

    public List<FoodOrder> getAllFoodOrders(){
        return foodOrderRepository.findAll();
    }

    public FoodOrder getFoodOrderById(Long orderId){
        return foodOrderRepository.findById(orderId).orElseThrow(() -> new OrderNotAvailable("Order is not available with this id"));
    }

}
