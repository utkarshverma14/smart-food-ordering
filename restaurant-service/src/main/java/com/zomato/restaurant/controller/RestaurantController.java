package com.zomato.restaurant.controller;

import com.zomato.restaurant.entity.Restaurant;
import com.zomato.restaurant.service.RestaurantService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    // Add a new restaurant
    @PostMapping
    public ResponseEntity<Restaurant> addRestaurant(
            @Valid @RequestBody Restaurant restaurant) {

        Restaurant savedRestaurant =
                restaurantService.addRestaurant(restaurant);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedRestaurant);
    }

    // Get all restaurants
    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {

        return ResponseEntity.ok(
                restaurantService.getAllRestaurants()
        );
    }

    // Get restaurant by ID
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurantById(
            @PathVariable Long id) {

        Restaurant restaurant =
                restaurantService.getRestaurantById(id);

        if (restaurant == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(restaurant);
    }

    // Get restaurants by cuisine
    @GetMapping("/cuisine/{cuisine}")
    public ResponseEntity<List<Restaurant>> getRestaurantsByCuisine(
            @PathVariable String cuisine) {

        return ResponseEntity.ok(
                restaurantService.getRestaurantsByCuisine(cuisine)
        );
    }

    // Get active restaurants
    @GetMapping("/active")
    public ResponseEntity<List<Restaurant>> getActiveRestaurants() {

        return ResponseEntity.ok(
                restaurantService.getActiveRestaurants()
        );
    }

    // Search restaurant by name
    @GetMapping("/search")
    public ResponseEntity<List<Restaurant>> searchRestaurants(
            @RequestParam String name) {

        return ResponseEntity.ok(
                restaurantService.searchRestaurants(name)
        );
    }

    // Update restaurant
    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> updateRestaurant(
            @PathVariable Long id,
            @Valid @RequestBody Restaurant restaurant) {

        Restaurant updatedRestaurant =
                restaurantService.updateRestaurant(id, restaurant);

        if (updatedRestaurant == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedRestaurant);
    }

    // Delete restaurant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRestaurant(
            @PathVariable Long id) {

        boolean deleted = restaurantService.deleteRestaurant(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}