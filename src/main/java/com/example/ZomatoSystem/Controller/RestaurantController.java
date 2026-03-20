package com.example.ZomatoSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZomatoSystem.DTO.ItemDTO;
import com.example.ZomatoSystem.Entity.Restaurant;
import com.example.ZomatoSystem.Service.RestaurantService;

@RestController
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;
    
    @PostMapping("/addRestaurant/{user_id}")
    public Restaurant addRestaurant(@PathVariable int user_id,@RequestBody Restaurant r) {
        return restaurantService.addRestaurant(user_id,r);
    }

    @GetMapping("/getAllRestaurants")
    public List<Restaurant> getAll() {
        return restaurantService.viewRestaurants();
    }

    @GetMapping("/viewMenu/{res_id}")
    public List<ItemDTO> viewMenu(@PathVariable int res_id) {
        return restaurantService.viewmenu(res_id);
    }
}
