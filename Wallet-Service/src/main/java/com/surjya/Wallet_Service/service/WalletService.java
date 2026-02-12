package com.surjya.Wallet_Service.service;

import com.surjya.Wallet_Service.util.WalletBalanceResponse;
import com.surjya.Wallet_Service.util.WalletOperationRequest;

import java.util.UUID;

public interface WalletService {

    public WalletBalanceResponse getBalance(UUID id);

    public void operate(WalletOperationRequest request);
}
