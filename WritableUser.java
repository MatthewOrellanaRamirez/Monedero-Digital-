package com.monedero.digital.service.builder;

import com.monedero.digital.model.Notification;

public class NotificationBuilder {
    private Long userId;
    private String message;
    private String type;

    public NotificationBuilder setUserId(Long userId) {
        this.userId = userId;
        return this;
    }

    public NotificationBuilder setMessage(String message) {
        this.message = message;
        return this;
    }

    public NotificationBuilder setType(String type) {
        this.type = type;
        return this;
    }

    public Notification build() {
        if (userId == null || message == null || type == null) {
            throw new RuntimeException("Faltan datos para la notificación");
        }
        return new Notification(userId, message, type);
    }
}