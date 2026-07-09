package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.Notification;
import com.financepro.financepro.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/user/{userId}")
    public List<Notification> getUserNotifications(
            @PathVariable Long userId) {

        return notificationService
                .getUserNotifications(userId);
    }

    @GetMapping("/user/{userId}/unread")
    public List<Notification> getUnreadNotifications(
            @PathVariable Long userId) {

        return notificationService
                .getUnreadNotifications(userId);
    }

    @PutMapping("/read/{notificationId}")
    public Notification markAsRead(
            @PathVariable Long notificationId) {

        return notificationService
                .markAsRead(notificationId);
    }
    @PostMapping("/test/{userId}")
    public Notification createTestNotification(
            @PathVariable Long userId) {

        return notificationService.createNotification(
                userId,
                "Test Notification",
                "FinancePro Notification Working");
    }
}