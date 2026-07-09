package com.financepro.financepro.kafka.event;

import java.time.LocalDateTime;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEvent {

    private Long userId;

    private String title;

    private String message;

    private LocalDateTime createdAt;

}