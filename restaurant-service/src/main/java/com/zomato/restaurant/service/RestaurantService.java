package com.zomato.restaurant.service;

import com.zomato.restaurant.entity.Restaurant;
import com.zomato.restaurant.repository.RestaurantRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    // Add a new restaurant
    public Restaurant addRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    // Get all restaurants
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    // Get restaurant by ID
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id).orElse(null);
    }

    // Get restaurants by cuisine
    public List<Restaurant> getRestaurantsByCuisine(String cuisine) {
        return restaurantRepository.findByCuisine(cuisine);
    }

    // Get only active restaurants
    public List<Restaurant> getActiveRestaurants() {
        return restaurantRepository.findByActiveTrue();
    }

    // Search restaurant by name
    public List<Restaurant> searchRestaurants(String name) {
        return restaurantRepository.findByNameContainingIgnoreCase(name);
    }

    // Update restaurant
    public Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant) {

        Restaurant existingRestaurant = restaurantRepository.findById(id)
                .orElse(null);

        if (existingRestaurant == null) {
            return null;
        }

        existingRestaurant.setName(updatedRestaurant.getName());
        existingRestaurant.setAddress(updatedRestaurant.getAddress());
        existingRestaurant.setCuisine(updatedRestaurant.getCuisine());
        existingRestaurant.setRating(updatedRestaurant.getRating());
        existingRestaurant.setPhone(updatedRestaurant.getPhone());
        existingRestaurant.setActive(updatedRestaurant.getActive());

        return restaurantRepository.save(existingRestaurant);
    }

    // Delete restaurant
    public boolean deleteRestaurant(Long id) {

        if (!restaurantRepository.existsById(id)) {
            return false;
        }

        restaurantRepository.deleteById(id);
        return true;
    }
}