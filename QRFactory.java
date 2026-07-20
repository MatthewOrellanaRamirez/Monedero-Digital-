package com.monedero.digital.service.bridge;

import org.springframework.stereotype.Component;

@Component
public class EmailSender implements MessageSender {
    @Override
    public void send(String destination, String message) {
        System.out.println("📧 [BRIDGE-EMAIL] Enviando a " + destination + ": " + message);
    }
}