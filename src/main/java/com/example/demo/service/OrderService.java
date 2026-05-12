package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.OrderItemRequest;
import com.example.demo.dto.OrderRequest;
import com.example.demo.model.FoodItem;
import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.repository.FoodRepository;
import com.example.demo.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    @Autowired
    private FoodRepository foodRepo;

    public Order placeOrder(OrderRequest request){

        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setStatus("PLACED");

        List<OrderItem> items = new ArrayList<>();
        double total = 0;

        for(OrderItemRequest itemReq : request.getItems()){

            FoodItem food = foodRepo.findById(itemReq.getFoodItemId())
                    .orElseThrow(() -> new RuntimeException("Food not found"));

            OrderItem item = new OrderItem();

            item.setOrder(order);
            item.setFoodItem(food);
            item.setQuantity(itemReq.getQuantity());

            double price = food.getPrice() * itemReq.getQuantity();

            item.setPrice(price);

            total += price;

            items.add(item);
        }

        order.setTotalPrice(total);
        order.setOrderItems(items);

        return repo.save(order);
    }

    public List<Order> getAllOrders(){
        return repo.findAll();
    }

    public Order getOrderById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Order updateOrderById(Long id, Order order){
        order.setId(id);
        return repo.save(order);
    }

    public String deleteById(Long id){
        repo.deleteById(id);
        return "Order deleted successfully";
    }

    public Order updateOrderStatus(Long id, String status){

        Order exist = repo.findById(id).orElse(null);

        if(exist != null){
            exist.setStatus(status);
            return repo.save(exist);
        }

        return null;
    }
}