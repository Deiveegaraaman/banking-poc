package com.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class TransactionResponse {
    private boolean success;
    private String message;
    private BigDecimal newBalance;
}