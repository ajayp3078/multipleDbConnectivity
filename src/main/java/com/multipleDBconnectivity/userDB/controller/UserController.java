package com.multipleDBconnectivity.userDB.controller;

import com.multipleDBconnectivity.userDB.entity.User;
import com.multipleDBconnectivity.userDB.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    UserRepository userRepository;

    @PostMapping("/api/v1/user")
    public User saveUser(@RequestBody User user){
        return userRepository.save(user);
    }

    @GetMapping("api/v1/users")
    public List<User> getUserList(){
        return userRepository.findAll();
    }

}
