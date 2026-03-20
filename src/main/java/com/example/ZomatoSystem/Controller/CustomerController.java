package com.example.ZomatoSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZomatoSystem.Entity.Customer;
import com.example.ZomatoSystem.Service.CustomerService;

@RestController
public class CustomerController {
    
    @Autowired
    private CustomerService customerService;

    @PostMapping("/addCustomer")
    public Customer addCustomer(@RequestBody Customer c) {
        return customerService.addCustomer(c);
    }

    
    @GetMapping("/viewAllCustomers")
    public List<Customer> getAllCustomers() {
        return customerService.viewCust();
    }

}
