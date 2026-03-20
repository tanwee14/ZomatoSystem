package com.example.ZomatoSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZomatoSystem.Entity.MenuItem;
import com.example.ZomatoSystem.Entity.Restaurant;
import com.example.ZomatoSystem.Repository.MenuItemRepository;
import com.example.ZomatoSystem.Repository.RestaurantRepository;

@Service
public class MenuItemService {
    @Autowired
    private MenuItemRepository menuItemRepository;
    @Autowired
    private RestaurantRepository restaurantRepository;

    public MenuItem addItem(int restaurant_id, MenuItem item) {
        Restaurant res = restaurantRepository.findById(restaurant_id).orElse(null);
        List<MenuItem> items = res.getItems();
        items.add(item);
        res.setItems(items);
        restaurantRepository.save(res);
        item.setRestaurant(res);
        return menuItemRepository.save(item);
    }
    
}
