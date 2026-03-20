package com.example.ZomatoSystem.DTO;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderDTO {

    private Integer userId;
    private Integer restaurantId;
    private List<List<Integer>> itemIds;

}