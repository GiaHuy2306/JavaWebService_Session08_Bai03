package com.ex03.service;

public interface PaymentService {

    void processDomesticPayment(
            Double amount,
            String currency
    );

    void processInternationalPayment(
            Double amount,
            String currency
    );

    void processRefund(
            String transactionCode,
            Double amount
    );
}
