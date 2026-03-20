package com.example.ZomatoSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZomatoSystem.Entity.MenuItem;
import com.example.ZomatoSystem.Service.MenuItemService;

@RestController
public class MenuItemController {
    @Autowired
    private MenuItemService menuItemService;

    @PostMapping("/addMenuItem/{id}")
    public MenuItem addItem( @PathVariable int id,@RequestBody MenuItem m) {
        return menuItemService.addItem(id, m);
    }
}
