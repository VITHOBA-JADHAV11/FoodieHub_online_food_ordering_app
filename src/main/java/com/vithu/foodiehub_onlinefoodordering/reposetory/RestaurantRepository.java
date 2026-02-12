package com.vithu.foodiehub_onlinefoodordering.reposetory;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vithu.foodiehub_onlinefoodordering.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
