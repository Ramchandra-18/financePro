package com.financepro.financepro.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.Notification;
import com.financepro.financepro.entity.User;
import com.financepro.financepro.exception.NotificationNotFoundException;
import com.financepro.financepro.exception.UserNotFoundException;
import com.financepro.financepro.repository.NotificationRepository;
import com.financepro.financepro.repository.UserRepository;
import com.financepro.financepro.service.NotificationService;

@Service
public class NotificationServiceImpl
        implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Notification createNotification(
            Long userId,
            String title,
            String message) {

        User user =
                userRepository.findById(userId)
                .orElseThrow(() ->
                new UserNotFoundException(
                        "User Not Found"));

        Notification notification =
                Notification.builder()
                .title(title)
                .message(message)
                .createdDate(LocalDateTime.now())
                .readStatus(false)
                .user(user)
                .build();

        return notificationRepository.save(
                notification);
    }

    @Override
    public List<Notification> getUserNotifications(
            Long userId) {

        return notificationRepository
                .findByUserUserId(userId);
    }

    @Override
    public List<Notification> getUnreadNotifications(
            Long userId) {

        return notificationRepository
                .findByUserUserIdAndReadStatusFalse(
                        userId);
    }

    @Override
    public Notification markAsRead(
            Long notificationId) {

        Notification notification =
                notificationRepository.findById(
                        notificationId)
                .orElseThrow(() ->
                new NotificationNotFoundException(
                        "Notification Not Found"));

        notification.setReadStatus(true);

        return notificationRepository.save(
                notification);
    }
}