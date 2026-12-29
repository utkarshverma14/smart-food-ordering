
package com.zomato.order.service;

import com.zomato.order.client.RestaurantClient;
import com.zomato.order.dto.RestaurantResponse;
import com.zomato.order.entity.Order;
import com.zomato.order.repository.OrderRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestaurantClient restaurantClient;

    public OrderService(
            OrderRepository orderRepository,
            RestaurantClient restaurantClient) {
        this.orderRepository = orderRepository;
        this.restaurantClient = restaurantClient;
    }

    public Order placeOrder(Order order) {

        RestaurantResponse restaurant =
                restaurantClient.getRestaurantById(order.getRestaurantId());

        if (restaurant == null || !Boolean.TRUE.equals(restaurant.getActive())) {
            throw new RuntimeException("Restaurant not found or inactive");
        }

        order.setStatus("PLACED");
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getOrdersByRestaurant(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);

        if (order == null) {
            return null;
        }

        order.setStatus(status);
        return orderRepository.save(order);
    }

    public boolean cancelOrder(Long id) {
        Order order = getOrderById(id);

        if (order == null) {
            return false;
        }

        order.setStatus("CANCELLED");
        orderRepository.save(order);
        return true;
    }
}
