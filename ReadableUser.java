package com.monedero.digital.service.bridge;

import org.springframework.stereotype.Component;

@Component
public class SmsSender implements MessageSender {
    @Override
    public void send(String destination, String message) {
        System.out.println("📱 [BRIDGE-SMS] Enviando a " + destination + ": " + message);
    }
}