package com.example.ZomatoSystem.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ZomatoSystem.DTO.AllOrder;
import com.example.ZomatoSystem.DTO.OrderDTO;
import com.example.ZomatoSystem.DTO.OrderResponseDTO;
import com.example.ZomatoSystem.DTO.UpdateDTO;
import com.example.ZomatoSystem.DTO.UpdatedOrderDTO;
import com.example.ZomatoSystem.Entity.MenuItem;
import com.example.ZomatoSystem.Entity.Orders;
import com.example.ZomatoSystem.Entity.Restaurant;
import com.example.ZomatoSystem.Entity.User;
import com.example.ZomatoSystem.Repository.MenuItemRepository;
import com.example.ZomatoSystem.Repository.OrderRepository;
import com.example.ZomatoSystem.Repository.RestaurantRepository;
import com.example.ZomatoSystem.Repository.UserRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private MenuItemRepository menuItemRepository;

    public OrderResponseDTO placeOrder(OrderDTO dto) {

        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));

        Restaurant restaurant = restaurantRepository.findById(dto.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        List<List<Integer>> items = dto.getItemIds();
        List<String> orderItems = new ArrayList<>();
        double total = 0;
        for (List<Integer> item : items) {
            MenuItem curritem = menuItemRepository.findById(item.get(0))
                    .orElseThrow(() -> new RuntimeException("Menu Item not found"));
            int quantity = item.get(1);
            if (curritem.getItem_stock() >= quantity) {
                total += curritem.getItem_price() * quantity;
                curritem.setItem_stock(curritem.getItem_stock() - quantity);
                orderItems.add(curritem.getItem_name());
            } else {
                throw new RuntimeException("Item out of stock");
            }
            menuItemRepository.save(curritem);
        }

        Orders order = new Orders();
        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setOrderAmount(total);
        order.setOrderTime(LocalDate.now());

        Orders savedOrder = orderRepository.save(order);

        user.getOrders().add(savedOrder);
        restaurant.getOrders().add(savedOrder);

        userRepository.save(user);
        restaurantRepository.save(restaurant);

        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(savedOrder.getOrder_id());
        response.setUsername(user.getUsername());
        response.setRestaurantName(restaurant.getRestaurant_name());
        response.setItems(orderItems);
        response.setTotalBill(total);
        return response;
    }
    
    public List<AllOrder> getAllOrders() {
        List<Orders> ordList = orderRepository.findAll();
        List<AllOrder> res = new ArrayList<>();
        for (Orders o : ordList) {
            AllOrder curr = new AllOrder();
            curr.setOrder_id(o.getOrder_id());
            curr.setOrderAmount(o.getOrderAmount());
            curr.setOrderTime(o.getOrderTime());
            if (o.getRestaurant() != null) {
                Restaurant r = restaurantRepository
                        .findById(o.getRestaurant().getRestaurant_id())
                        .orElse(null);
                if (r != null) {
                    curr.setRestaurant_name(r.getRestaurant_name());
                }
            }
            if (o.getUser() != null) {
                User u = userRepository
                        .findById(o.getUser().getUser_id())
                        .orElse(null);
                if (u != null) {
                    curr.setUsername(u.getUsername());
                }
            }
            res.add(curr);
        }
        return res;
    }
    
    public UpdatedOrderDTO editOrder(int order_id, UpdateDTO u) {
        List<List<Integer>> prevOrder = u.getPrevOrder();
        List<List<Integer>> updatedOrder = u.getNewOrder();
        Orders o = orderRepository.findById(order_id).orElse(null);
        double total = 0.0;
        for (int i = 0; i < prevOrder.size(); i++) {
            int itemId = prevOrder.get(i).get(0);
            MenuItem m = menuItemRepository.findById(itemId).orElse(null);
            int quantity = prevOrder.get(i).get(1);
            if (quantity != updatedOrder.get(i).get(1)) {

                int diff = Math.abs(quantity - updatedOrder.get(i).get(1));
                if (quantity > updatedOrder.get(i).get(1)) {
                    m.setItem_stock(m.getItem_stock() + diff);
                } else {
                    m.setItem_stock(m.getItem_stock() - diff);
                }
            }
            menuItemRepository.save(m);
            total += m.getItem_price() * updatedOrder.get(i).get(1);
        }

        o.setOrderAmount(total);
        orderRepository.save(o);
        UpdatedOrderDTO upd = new UpdatedOrderDTO();
        upd.setTotalBill(total);
        upd.setUpdatedItems(updatedOrder);
        return upd;
    }
}