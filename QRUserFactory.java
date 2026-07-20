package com.monedero.digital.service.bridge;

import org.springframework.stereotype.Component;

public class SecurityAlert extends Alert {

    public SecurityAlert(MessageSender sender) {
        super(sender);
    }

    @Override
    public void notify(String destination, String details) {
        String msg = "⚠️ ALERTA DE SEGURIDAD ⚠️: " + details;
        sender.send(destination, msg);
    }
}