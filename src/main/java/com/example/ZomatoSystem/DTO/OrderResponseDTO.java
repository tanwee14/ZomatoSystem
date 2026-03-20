package com.example.ZomatoSystem.DTO;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderResponseDTO {

    private Integer orderId;
    private String username;
    private String restaurantName;
    private List<String> items;
    private double totalBill;

}