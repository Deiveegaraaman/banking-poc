package com.banking.service;

import com.banking.dto.TransactionRequest;
import com.banking.dto.TransactionResponse;
import com.banking.entity.Card;
import com.banking.entity.Transaction;
import com.banking.repository.CardRepository;
import com.banking.repository.TransactionRepository;
import com.banking.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class System2Service {

    private final CardRepository cardRepository;
    private final TransactionRepository transactionRepository;

    @Transactional
    public TransactionResponse validateAndProcess(TransactionRequest request) {
        log.info("System 2: Validating card: {}", request.getCardNumber());

        // Check if card exists
        Card card = cardRepository.findByCardNumber(request.getCardNumber()).orElse(null);

        if (card == null) {
            log.warn("System 2: Invalid card number");
            saveTransaction(request, "FAILED", "Invalid card");
            return new TransactionResponse(false, "Invalid card", null);
        }

        // Validate PIN using SHA-256
        String hashedInputPin = SecurityUtil.hashPin(request.getPin());
        if (!hashedInputPin.equals(card.getHashedPin())) {
            log.warn("System 2: Invalid PIN for card: {}", request.getCardNumber());
            saveTransaction(request, "FAILED", "Invalid PIN");
            return new TransactionResponse(false, "Invalid PIN", null);
        }

        // Process based on type
        if (request.getType().equals("withdraw")) {
            return processWithdrawal(card, request);
        } else {
            return processTopup(card, request);
        }
    }

    private TransactionResponse processWithdrawal(Card card, TransactionRequest request) {
        // Check sufficient balance
        if (card.getBalance().compareTo(request.getAmount()) < 0) {
            log.warn("System 2: Insufficient balance for card: {}", request.getCardNumber());
            saveTransaction(request, "FAILED", "Insufficient balance");
            return new TransactionResponse(false, "Insufficient balance", card.getBalance());
        }

        // Deduct amount
        BigDecimal newBalance = card.getBalance().subtract(request.getAmount());
        card.setBalance(newBalance);
        cardRepository.save(card);

        log.info("System 2: Withdrawal successful. New balance: {}", newBalance);
        saveTransaction(request, "SUCCESS", null);
        return new TransactionResponse(true, "Withdrawal successful", newBalance);
    }

    private TransactionResponse processTopup(Card card, TransactionRequest request) {

        BigDecimal newBalance = card.getBalance().add(request.getAmount());
        card.setBalance(newBalance);
        cardRepository.save(card);

        log.info("System 2: Top-up successful. New balance: {}", newBalance);
        saveTransaction(request, "SUCCESS", null);
        return new TransactionResponse(true, "Top-up successful", newBalance);
    }

    private void saveTransaction(TransactionRequest request, String status, String reason) {
        Transaction transaction = new Transaction();
        transaction.setCardNumber(request.getCardNumber());
        transaction.setType(request.getType());
        transaction.setAmount(request.getAmount());
        transaction.setStatus(status);
        transaction.setReason(reason);
        transactionRepository.save(transaction);
    }
}
