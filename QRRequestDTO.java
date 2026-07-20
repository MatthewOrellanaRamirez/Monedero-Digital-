package com.monedero.digital.controller;

import com.monedero.digital.dto.QRRequestDTO;
import com.monedero.digital.model.QRPayment;
import com.monedero.digital.service.QRService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/qr")
@CrossOrigin(origins = "*")
public class QRController {

    private final QRService qrService;

    public QRController(QRService qrService) {
        this.qrService = qrService;
    }

    @PostMapping("/generate")
    public ResponseEntity<QRPayment> generate(@RequestBody QRRequestDTO dto) throws Exception {
        return ResponseEntity.ok(qrService.generateQR(dto));
    }

    @PostMapping("/pay")
    public ResponseEntity<QRPayment> pay(@RequestBody Map<String, String> payload) {
        String qrText = payload.get("qrCode");
        return ResponseEntity.ok(qrService.payQR(qrText));
    }
}