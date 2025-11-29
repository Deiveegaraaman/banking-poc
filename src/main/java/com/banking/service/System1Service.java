package com.banking.service;

import com.banking.dto.TransactionRequest;
import com.banking.dto.TransactionResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class System1Service {

    private final System2Service system2Service;

    public TransactionResponse processTransaction(TransactionRequest request) {
        log.info("System 1: Received transaction request for card: {}", request.getCardNumber());

        // Validation
        if (request.getCardNumber() == null || request.getCardNumber().isEmpty()) {
            return new TransactionResponse(false, "Card number is required", null);
        }

        if (request.getPin() == null || request.getPin().isEmpty()) {
            return new TransactionResponse(false, "PIN is required", null);
        }

        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return new TransactionResponse(false, "Amount must be positive", null);
        }

        if (request.getType() == null ||
                (!request.getType().equals("withdraw") && !request.getType().equals("topup"))) {
            return new TransactionResponse(false, "Type must be 'withdraw' or 'topup'", null);
        }

        // Only cards starting with '4'
        if (!request.getCardNumber().startsWith("4")) {
            log.warn("System 1: Card range not supported for card: {}", request.getCardNumber());
            return new TransactionResponse(false, "Card range not supported", null);
        }

        // Route to 2nd systemd(System2)
        log.info("System 1: Routing to System 2");
        return system2Service.validateAndProcess(request);
    }
}