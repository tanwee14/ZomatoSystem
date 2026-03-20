package com.example.ZomatoSystem.DTO;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AllOrder {
    private Integer order_id;
    private double orderAmount;
    private LocalDate orderTime;
    private String Restaurant_name;
    private String username;
}
