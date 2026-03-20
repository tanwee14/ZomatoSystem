package com.example.ZomatoSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZomatoSystem.Entity.Customer;
import com.example.ZomatoSystem.Entity.User;
import com.example.ZomatoSystem.Repository.CustomerRepository;
import com.example.ZomatoSystem.Repository.UserRepository;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private UserRepository userRepository;

    public Customer addCustomer(Customer cust) {
        String username = "";
        if (cust.getCustomer_name() != null) {
            username = cust.getCustomer_name().toLowerCase().toCharArray()[0]+ "123";
        }
        String password = "abc123";
        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        u.setRole(cust.getRole());
        Customer saved = customerRepository.save(cust);
        u.setCustomer(cust);
        userRepository.save(u);
        saved.setUser(u);
        customerRepository.save(saved);
        return saved;
    }

    public List<Customer> viewCust() {
        return customerRepository.findAll();
    }
}
