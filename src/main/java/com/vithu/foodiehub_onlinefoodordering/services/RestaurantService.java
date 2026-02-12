package com.vithu.foodiehub_onlinefoodordering.services;

import java.util.List;
import org.springframework.stereotype.Service;
import com.vithu.foodiehub_onlinefoodordering.entity.Restaurant;
import com.vithu.foodiehub_onlinefoodordering.reposetory.RestaurantRepository;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant saveRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }
}
