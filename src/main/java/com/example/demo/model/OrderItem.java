package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class OrderItem {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn( name = "food_item_id")
    private FoodItem foodItem;

    private int quantity;

    private double price;
    
    public void setId(Long id){
        this.id = id;
    }
    public Long getId(){
        return id;
    }
    public void setOrder(Order order){
        this.order = order;
    }
    public Order getOrder(){
        return order;
    }
    public void setFoodItem(FoodItem foodItem){
        this.foodItem = foodItem;
    }
    public FoodItem getFoodItem(){
        return foodItem;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setPrice(double price){
        this.price = price;
    } 
    public double getPrice(){
        return price;
    }

}
