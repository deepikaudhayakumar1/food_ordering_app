package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.OrderItem;
import com.example.demo.repository.OrderItemRepository;

@Service
public class OrderItemService {
    
    @Autowired
    private OrderItemRepository repo;

    public OrderItem addOrderItem(OrderItem orderItem){
        return repo.save(orderItem);
    }

    public List<OrderItem> getAllOrderItems(){
        return repo.findAll();
    }


    public OrderItem updateOrderItemById(Long id, OrderItem orderItem){
        orderItem.setId(id);
        return repo.save(orderItem);
    }

    public List<OrderItem> getItemByOrderId(Long orderId){
        return repo.findByOrderId(orderId);
    }

    public OrderItem getOrderItemById(Long id){
        return repo.findById(id).orElse(null);
    }

    public String deleteOrderItemById(Long id){
        repo.deleteById(id);
        return "Order item deleted successfully";
    }
}
