package com.zomato.restaurant.repository;

import com.zomato.restaurant.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    List<Restaurant> findByCuisine(String cuisine);

    List<Restaurant> findByActiveTrue();

    List<Restaurant> findByNameContainingIgnoreCase(String name);
}