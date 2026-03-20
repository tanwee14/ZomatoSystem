package com.example.ZomatoSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZomatoSystem.Entity.User;
import com.example.ZomatoSystem.Service.UserService;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/viewUsers")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
}
