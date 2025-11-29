package com.banking.controller;

import com.banking.dto.TransactionRequest;
import com.banking.dto.TransactionResponse;
import com.banking.service.System1Service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system1")
@RequiredArgsConstructor
public class System1Controller {

    private final System1Service system1Service;

    @PostMapping("/transaction")
    public ResponseEntity<TransactionResponse> processTransaction(@RequestBody TransactionRequest request) {
        TransactionResponse response = system1Service.processTransaction(request);
        return ResponseEntity.ok(response);
    }
}
