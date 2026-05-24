package com.ex03.controller;

import com.ex03.model.dto.PaymentRequestDTO;
import com.ex03.model.dto.RefundRequestDTO;
import com.ex03.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping("/domestic")
    public ResponseEntity<?> domestic(
            @Valid
            @RequestBody
            PaymentRequestDTO dto) {

        service.processDomesticPayment(
                dto.getAmount(),
                dto.getCurrency()
        );

        return ResponseEntity.ok("Success");
    }

    @PostMapping("/international")
    public ResponseEntity<?> international(
            @Valid
            @RequestBody
            PaymentRequestDTO dto) {

        service.processInternationalPayment(
                dto.getAmount(),
                dto.getCurrency()
        );

        return ResponseEntity.ok("Success");
    }

    @PostMapping("/refund")
    public ResponseEntity<?> refund(
            @Valid
            @RequestBody
            RefundRequestDTO dto) {

        service.processRefund(
                dto.getTransactionCode(),
                dto.getAmount()
        );

        return ResponseEntity.ok("Refund success");
    }
}
