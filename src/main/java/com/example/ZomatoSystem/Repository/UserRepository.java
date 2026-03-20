package com.example.ZomatoSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ZomatoSystem.Entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
    
}
