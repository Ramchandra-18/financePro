package com.financepro.financepro.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    private String title;

    private String message;

    private LocalDateTime createdDate;

    private boolean readStatus;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}