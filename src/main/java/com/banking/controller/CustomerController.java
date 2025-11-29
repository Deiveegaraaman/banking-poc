package com.banking.controller;

import com.banking.entity.Card;
import com.banking.entity.Transaction;
import com.banking.repository.CardRepository;
import com.banking.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final TransactionRepository transactionRepository;
    private final CardRepository cardRepository;

    @GetMapping("/transactions/{cardNumber}")
    public ResponseEntity<List<Transaction>> getCustomerTransactions(@PathVariable String cardNumber) {
        return ResponseEntity.ok(transactionRepository.findByCardNumber(cardNumber));
    }

    @GetMapping("/balance/{cardNumber}")
    public ResponseEntity<Card> getBalance(@PathVariable String cardNumber) {
        return cardRepository.findByCardNumber(cardNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}