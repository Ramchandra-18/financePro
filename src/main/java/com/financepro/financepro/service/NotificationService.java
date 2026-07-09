package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.Notification;

public interface NotificationService {

    Notification createNotification(
            Long userId,
            String title,
            String message);

    List<Notification> getUserNotifications(
            Long userId);

    List<Notification> getUnreadNotifications(
            Long userId);

    Notification markAsRead(
            Long notificationId);
}