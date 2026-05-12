package com.example.demo.service;

import java.util.List;

import com.example.demo.model.User; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.UserRepository;

@Service
public class UserService {
    
    @Autowired
    private UserRepository repo;

    public User addUser(User user){
        return repo.save(user);
    }

    public List<User> getAllUsers(){
        return repo.findAll();
    }

    public User FindUserById(Long id){
        return repo.findById(id).orElse(null);
    }
   
    public User UpdateUser(Long id, User user){
        user.setId(id);
        return repo.save(user);
    }

    public String deleteById(Long id){
        repo.deleteById(id);
        return "User deleted successfully";
    }


}
