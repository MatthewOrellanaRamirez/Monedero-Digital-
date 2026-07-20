package com.monedero.digital.controller;

import com.monedero.digital.service.bridge.Alert;
import com.monedero.digital.service.bridge.EmailSender;
import com.monedero.digital.service.bridge.SmsSender;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bridge")
@CrossOrigin(origins = "*")
public class BridgeController {

    private final EmailSender emailSender;
    private final SmsSender smsSender;

    public BridgeController(EmailSender emailSender, SmsSender smsSender) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    // PATRÓN BRIDGE EN ACCIÓN
    @GetMapping("/test")
    public ResponseEntity<Map<String, String>> testBridge() {
        // La misma alerta de seguridad, enviada por dos canales distintos (Bridge)
        Alert emailAlert = new com.monedero.digital.service.bridge.SecurityAlert(emailSender);
        Alert smsAlert = new com.monedero.digital.service.bridge.SecurityAlert(smsSender);

        emailAlert.notify("admin@gmail.com", "Inicio de sesión desde un nuevo dispositivo.");
        smsAlert.notify("+51987654321", "Inicio de sesión desde un nuevo dispositivo.");

        return ResponseEntity.ok(Map.of("status", "Alertas de seguridad enviadas por Email y SMS usando el patrón Bridge"));
    }
}