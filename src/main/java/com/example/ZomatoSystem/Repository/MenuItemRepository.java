package com.example.ZomatoSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ZomatoSystem.Entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {
    
}
