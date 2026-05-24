package com.ex03.service;

import com.ex03.customer_annotation.RequireManagerApproval;
import com.ex03.customer_annotation.RequireOtp;
import com.ex03.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import com.ex03.model.entity.Transaction;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl
        implements PaymentService {

    private final TransactionRepository repository;

    @Override
    public void processDomesticPayment(
            Double amount,
            String currency) {

        saveTransaction(
                amount,
                currency,
                "DOMESTIC"
        );
    }

    @Override
    @RequireOtp
    public void processInternationalPayment(
            Double amount,
            String currency) {

        saveTransaction(
                amount,
                currency,
                "INTERNATIONAL"
        );
    }

    @Override
    @RequireManagerApproval
    public void processRefund(
            String transactionCode,
            Double amount) {

        Transaction transaction = new Transaction();

        transaction.setTransactionCode(
                transactionCode
        );

        transaction.setAmount(amount);

        transaction.setType("REFUND");

        repository.save(transaction);
    }

    private void saveTransaction(
            Double amount,
            String currency,
            String type) {

        Transaction transaction
                = new Transaction();

        transaction.setAmount(amount);
        transaction.setCurrency(currency);
        transaction.setType(type);

        repository.save(transaction);
    }
}
