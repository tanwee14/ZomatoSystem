package com.example.ZomatoSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ZomatoSystem.Entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer>{
    
}
