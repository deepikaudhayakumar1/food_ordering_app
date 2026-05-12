package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.FoodItem;
import com.example.demo.service.FoodService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/foods")
@CrossOrigin
public class FoodController {

    @Autowired
    private FoodService service;

    @PostMapping
    public FoodItem addFood(@RequestBody FoodItem food){
       return service.addFood(food);
    }

    @GetMapping
    public List<FoodItem> getAllFood(){
        return service.getAllFood();
    }

    @PutMapping("/{id}")
    public FoodItem updateFood(@PathVariable Long id, @RequestBody FoodItem food){
        return service.updateFoodById(id, food);
    }

    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable Long id){
        return service.deleteFood(id);
    }

}