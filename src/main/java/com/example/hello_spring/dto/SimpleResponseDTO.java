package com.example.hello_spring.dto;

import java.time.LocalDateTime;

public class SimpleResponseDTO {
    private String message;
    private LocalDateTime timestamp;
    private boolean success;

    public SimpleResponseDTO(String message, LocalDateTime timestamp, boolean success) {
        this.message = message;
        this.timestamp = timestamp;
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public boolean isSuccess() {
        return success;
    }
}
