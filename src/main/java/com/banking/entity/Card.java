package com.banking.entity;
import jakarta.persistence.*;
        import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Card {
    @Id
    private String cardNumber;

    private String hashedPin;

    private BigDecimal balance;

    private String customerId;

    private String cardHolderName;
}