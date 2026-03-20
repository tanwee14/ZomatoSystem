package com.example.ZomatoSystem.DTO;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdatedOrderDTO {
    private List<List<Integer>> updatedItems;
    private double totalBill;
}
