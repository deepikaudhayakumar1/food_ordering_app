package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.OrderRequest;
import com.example.demo.model.Order;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping("/place")
    public Order placeOrder(@RequestBody OrderRequest request) {
        return service.placeOrder(request);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        return service.deleteById(id);
    }
}




// package com.example.demo.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.CrossOrigin;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.service.annotation.DeleteExchange;

// import com.example.demo.model.Order;
// import com.example.demo.service.OrderService;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.PutMapping;




// @RestController
// @RequestMapping("/orders")
// @CrossOrigin
// public class OrderController {
//     @Autowired
//     private OrderService service;

//     @PostMapping  
//     public Order createOrder(@RequestBody Order order){
//         return service.createOrder(order);
//     }


//     @GetMapping 
//     public List<Order> getAllOrders(){
//         return service.getAllOrders();
//     }

//     @GetMapping("/{id}")
//     public Order getOrderById(@PathVariable Long id){
//         return service.getOrderById(id);
//     }

//     @PutMapping("/{id}")
//     public Order updateOrderById(@PathVariable Long id, @RequestBody  Order order){
//         return service.updateOrderById(id, order);
//     }

//     @DeleteMapping("/{id}")
//     public String deleteOrederById(@PathVariable Long id){
//         return service.deleteById(id);
//     }

//     @PutMapping("/{id}/status")
//     public Order updateOrderStatus(@PathVariable Long id, @RequestParam String status){
//         return service.updateOrderStatus(id, status);
//     }
// }
