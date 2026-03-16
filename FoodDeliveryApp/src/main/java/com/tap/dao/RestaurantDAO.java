package com.tap.dao;

import java.util.List;                     // ✅ REQUIRED
import com.tap.model.Restaurant;           // ✅ REQUIRED

public interface RestaurantDAO {
    
    int addRestaurant(Restaurant restaurant);

    Restaurant getRestaurant(int restaurantId);

    void updateRestaurant(Restaurant restaurant);

    void deleteRestaurant(int restaurantId);

    List<Restaurant> getAllRestaurants();
}