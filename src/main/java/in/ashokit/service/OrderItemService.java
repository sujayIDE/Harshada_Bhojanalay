package in.ashokit.service;

import in.ashokit.entity.OrderItem;
import in.ashokit.exception.OrderItemNotAvailable;
import in.ashokit.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    public List<OrderItem> getAllOrderItems(){
       return orderItemRepository.findAll();
    }

    public OrderItem getOrderItemById(Long orderItemId){
       return orderItemRepository.findById(orderItemId).orElseThrow(()->new OrderItemNotAvailable("Order Item is not available"));
    }
}
