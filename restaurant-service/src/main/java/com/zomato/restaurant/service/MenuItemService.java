package com.zomato.restaurant.service;

import com.zomato.restaurant.entity.MenuItem;
import com.zomato.restaurant.repository.MenuItemRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    // Get all menu items of a restaurant
    public List<MenuItem> getMenuByRestaurantId(Long restaurantId) {
        return menuItemRepository.findByRestaurantIdAndAvailableTrue(restaurantId);
    }

    // Add a menu item
    public MenuItem addMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }

    // Get menu item by ID
    public MenuItem getMenuItemById(Long id) {
        return menuItemRepository.findById(id).orElse(null);
    }

    // Delete menu item
    public boolean deleteMenuItem(Long id) {
        if (!menuItemRepository.existsById(id)) {
            return false;
        }

        menuItemRepository.deleteById(id);
        return true;
    }
}
