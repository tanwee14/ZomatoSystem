package com.example.ZomatoSystem.Entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Restaurant {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer restaurant_id;
    @Column(nullable=false)
    private String restaurant_name;
    @Column(nullable=false)
    private String restaurant_address;


    @OneToMany(mappedBy = "restaurant")
    private List<MenuItem> items;

    @OneToMany
    private List<Orders> orders;

}
