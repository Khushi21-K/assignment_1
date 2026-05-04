package com.example.inventoryapi.controller;

import com.example.inventoryapi.model.NotificationPayload;
import com.example.inventoryapi.service.DeviceNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    @Autowired
    private DeviceNotificationService notificationService;

    // GET /api/devices/deviceConfigNotification
    @GetMapping("/deviceConfigNotification")
    public ResponseEntity<?> deviceConfigNotification() {

        List<NotificationPayload> notifications = notificationService.deviceConfigNotification();

        Map<String, Object> response = new HashMap<>();

        if (notifications.isEmpty()) {
            response.put("status", "ok");
            response.put("message", "No configuration changes detected.");
            response.put("totalNotifications", 0);
            return ResponseEntity.ok(response);
        }

        response.put("status", "notifications_triggered");
        response.put("totalNotifications", notifications.size());
        response.put("notifications", notifications);
        return ResponseEntity.ok(response);
    }
}
