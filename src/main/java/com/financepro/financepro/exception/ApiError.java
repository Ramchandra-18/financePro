package com.financepro.financepro.exception;

import java.time.LocalDateTime;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiError {

    private int status;

    private String error;

    private String message;

    private LocalDateTime timestamp;
}