package com.surjya.Wallet_Service.controller;


import com.surjya.Wallet_Service.service.WalletService;
import com.surjya.Wallet_Service.util.WalletBalanceResponse;
import com.surjya.Wallet_Service.util.WalletOperationRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    @PostMapping("/wallet")
    public ResponseEntity<Void> operate(
           /* @Valid*/ @RequestBody WalletOperationRequest request) {
        service.operate(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{id}")
    public ResponseEntity<WalletBalanceResponse> getBalance(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getBalance(id));
    }
}
