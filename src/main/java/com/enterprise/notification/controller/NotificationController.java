package com.enterprise.notification.controller;

import com.enterprise.notification.dto.NotificationRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {
        // In a real app, you would integrate JavaMailSender here.
        // For now, we simulate processing the notification.
        System.out.println("⚠️ [NOTIFICATION RECEIVED] Sending alert to User " + request.getUserId());
        System.out.println("Task Title: " + request.getTaskTitle());
        System.out.println("Content: " + request.getMessage());

        return ResponseEntity.ok("Notification dispatched successfully!");
    }
}