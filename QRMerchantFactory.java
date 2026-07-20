package com.monedero.digital.service.bridge;

public interface MessageSender {
    void send(String destination, String message);
}