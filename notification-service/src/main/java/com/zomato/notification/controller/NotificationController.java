package com.zomato.notification.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @PostMapping
    public ResponseEntity<Map<String, String>> sendNotification(
            @RequestBody Map<String, String> request) {

        String userId = request.get("userId");
        String message = request.get("message");

        if (userId == null || message == null) {
            Map<String, String> error = new HashMap<>();
            error.put("status", "FAILED");
            error.put("message", "User ID and notification message are required");

            return ResponseEntity.badRequest().body(error);
        }

        Map<String, String> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("userId", userId);
        response.put("message", "Notification request received successfully");

        return ResponseEntity.ok(response);
    }
}
