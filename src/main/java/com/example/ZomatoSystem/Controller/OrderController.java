package com.example.ZomatoSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZomatoSystem.DTO.AllOrder;
import com.example.ZomatoSystem.DTO.OrderDTO;
import com.example.ZomatoSystem.DTO.OrderResponseDTO;
import com.example.ZomatoSystem.DTO.UpdateDTO;
import com.example.ZomatoSystem.DTO.UpdatedOrderDTO;
import com.example.ZomatoSystem.Service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public OrderResponseDTO placeOrder(@RequestBody OrderDTO orderDTO) {
        return orderService.placeOrder(orderDTO);
    }
    
    @GetMapping("/view")
    public List<AllOrder> allOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping("/edit/{order_id}")
    public UpdatedOrderDTO update(@PathVariable int order_id,@RequestBody UpdateDTO up){
        return orderService.editOrder(order_id, up);
    }
}