package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.FoodItem;
import com.example.demo.repository.FoodRepository;

@Service
public class FoodService {
    
    @Autowired
    private FoodRepository repo;

    public FoodItem addFood(FoodItem food){
        return repo.save(food);
    }

    public List<FoodItem> getAllFood(){
        return repo.findAll();
    }

    public FoodItem updateFoodById(Long id, FoodItem food){
        food.setId(id);
        return repo.save(food);
    }

    // READ by id
    public FoodItem getFoodById(Long id){
        return repo.findById(id).orElse(null);
    }

    public String deleteFood(Long id){
        repo.deleteById(id);
        return "Food item deleted successfully";
    }
}
