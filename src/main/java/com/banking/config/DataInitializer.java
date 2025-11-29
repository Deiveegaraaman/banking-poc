package com.banking.config;

import com.banking.entity.Card;
import com.banking.repository.CardRepository;
import com.banking.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CardRepository cardRepository;

    @Override
    public void run(String... args) {

        Card card1 = new Card();
        card1.setCardNumber("4111111111111111");
        card1.setHashedPin(SecurityUtil.hashPin("1234"));
        card1.setBalance(new BigDecimal("1000.00"));
        card1.setCustomerId("CUST001");
        card1.setCardHolderName("John Doe");

        Card card2 = new Card();
        card2.setCardNumber("4222222222222222");
        card2.setHashedPin(SecurityUtil.hashPin("5678"));
        card2.setBalance(new BigDecimal("500.00"));
        card2.setCustomerId("CUST002");
        card2.setCardHolderName("Jane Smith");

        Card card3 = new Card();
        card3.setCardNumber("5333333333333333"); // card should be declined
        card3.setHashedPin(SecurityUtil.hashPin("9999"));
        card3.setBalance(new BigDecimal("2000.00"));
        card3.setCustomerId("CUST003");
        card3.setCardHolderName("Bob Johnson");

        cardRepository.save(card1);
        cardRepository.save(card2);
        cardRepository.save(card3);

        System.out.println("===========================================");
        System.out.println("Test Cards Initialized:");
        System.out.println("Card 1: 4111111111111111 | PIN: 1234 | Balance: $1000");
        System.out.println("Card 2: 4222222222222222 | PIN: 5678 | Balance: $500");
        System.out.println("Card 3: 5333333333333333 | PIN: 9999 | Balance: $2000 (Not Supported)");
        System.out.println("===========================================");
    }
}