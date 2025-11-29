package com.banking.controller;

import com.banking.dto.TransactionRequest;
import com.banking.dto.TransactionResponse;
import com.banking.service.System2Service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system2")
@RequiredArgsConstructor
public class System2Controller {

    private final System2Service system2Service;

    @PostMapping("/validate")
    public ResponseEntity<TransactionResponse> validateAndProcess(@RequestBody TransactionRequest request) {
        TransactionResponse response = system2Service.validateAndProcess(request);
        return ResponseEntity.ok(response);
    }
}