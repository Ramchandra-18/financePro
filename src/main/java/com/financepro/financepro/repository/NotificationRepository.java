package com.financepro.financepro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByUserUserId(
            Long userId);

    List<Notification> findByUserUserIdAndReadStatusFalse(
            Long userId);
}