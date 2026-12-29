package com.zomato.restaurant.controller;

import com.zomato.restaurant.entity.MenuItem;
import com.zomato.restaurant.repository.RestaurantRepository;
import com.zomato.restaurant.service.MenuItemService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants/{restaurantId}/menu")
public class MenuItemController {

    private final MenuItemService menuItemService;
    private final RestaurantRepository restaurantRepository;

    public MenuItemController(
            MenuItemService menuItemService,
            RestaurantRepository restaurantRepository) {
        this.menuItemService = menuItemService;
        this.restaurantRepository = restaurantRepository;
    }

    @GetMapping
    public ResponseEntity<List<MenuItem>> getMenu(
            @PathVariable Long restaurantId) {

        if (!restaurantRepository.existsById(restaurantId)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                menuItemService.getMenuByRestaurantId(restaurantId)
        );
    }

    @PostMapping
    public ResponseEntity<?> addMenuItem(
            @PathVariable Long restaurantId,
            @Valid @RequestBody MenuItem menuItem) {

        if (!restaurantRepository.existsById(restaurantId)) {
            return ResponseEntity.notFound().build();
        }

        menuItem.setRestaurantId(restaurantId);

        MenuItem savedItem = menuItemService.addMenuItem(menuItem);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }
}
