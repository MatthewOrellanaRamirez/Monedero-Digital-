package com.monedero.digital.service.bridge;

public abstract class Alert {
    protected MessageSender sender; // El puente (Bridge)

    public Alert(MessageSender sender) {
        this.sender = sender;
    }

    public abstract void notify(String destination, String details);
}