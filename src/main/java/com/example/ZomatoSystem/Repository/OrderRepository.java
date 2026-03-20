package com.example.ZomatoSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ZomatoSystem.Entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Integer>{
    
}
