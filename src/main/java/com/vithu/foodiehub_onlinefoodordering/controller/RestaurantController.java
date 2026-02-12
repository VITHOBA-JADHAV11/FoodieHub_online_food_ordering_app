package com.vithu.foodiehub_onlinefoodordering.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.vithu.foodiehub_onlinefoodordering.entity.Restaurant;
import com.vithu.foodiehub_onlinefoodordering.services.RestaurantService;

@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin("*")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @PostMapping
    public Restaurant addRestaurant(@RequestBody Restaurant restaurant) {
        return restaurantService.saveRestaurant(restaurant);
    }

    @GetMapping
    public List<Restaurant> getRestaurants() {
        return restaurantService.getAllRestaurants();
    }
}
