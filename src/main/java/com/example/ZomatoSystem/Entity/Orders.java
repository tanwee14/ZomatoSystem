package com.example.ZomatoSystem.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer order_id;
    private double orderAmount;
    private LocalDate orderTime;
    
    @ManyToOne
    @JoinColumn(name="restaurant_id")
    private Restaurant restaurant;
    
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
}
