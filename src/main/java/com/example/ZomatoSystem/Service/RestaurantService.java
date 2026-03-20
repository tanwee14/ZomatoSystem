package com.example.ZomatoSystem.Service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZomatoSystem.DTO.ItemDTO;
import com.example.ZomatoSystem.Entity.MenuItem;
import com.example.ZomatoSystem.Entity.Restaurant;
import com.example.ZomatoSystem.Entity.User;
import com.example.ZomatoSystem.Repository.RestaurantRepository;
import com.example.ZomatoSystem.Repository.UserRepository;

@Service
public class RestaurantService {
    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    public Restaurant addRestaurant(int user_id,Restaurant res) {
        User u = userRepository.findById(user_id).orElse(null);
        Restaurant r=null;
        if (u.getRole().equalsIgnoreCase("admin")) {
            r = restaurantRepository.save(res);
        }
        else {
            throw new RuntimeException("Role should be admin to add Restaurant");
        }
        return r;
    }

    public List<Restaurant> viewRestaurants() {
        return restaurantRepository.findAll();
    }

    public List<ItemDTO> viewmenu(int res_id) {
        Restaurant res = restaurantRepository.findById(res_id).orElse(null);
        List<MenuItem> items = res.getItems();
        List<ItemDTO> itemList = new ArrayList<>();
        for (MenuItem i : items) {
            ItemDTO curr = new ItemDTO();
            curr.setItem_name(i.getItem_name());
            curr.setItem_quantity(i.getItem_stock());
            curr.setItem_id(i.getItem_id());
            itemList.add(curr);
        }
        return itemList;
    }
    

}
