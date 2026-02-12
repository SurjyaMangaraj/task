package com.surjya.Wallet_Service.service;

import com.surjya.Wallet_Service.exception.InsufficientFundsException;
import com.surjya.Wallet_Service.exception.WalletNotFoundException;
import com.surjya.Wallet_Service.repository.WalletRepository;
import com.surjya.Wallet_Service.util.OperationType;
import com.surjya.Wallet_Service.util.WalletBalanceResponse;
import com.surjya.Wallet_Service.util.WalletOperationRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class WalletServiceImpl implements WalletService{

    @Autowired
    private WalletRepository repository;


    @Transactional
    public void operate(WalletOperationRequest request) {

        int updated;

        if (request.operationType() == OperationType.DEPOSIT) {
            updated = repository.deposit(request.walletId(), request.amount());
        } else {
            updated = repository.withdraw(request.walletId(), request.amount());
        }

        if (updated == 0) {
            if (!repository.existsById(request.walletId())) {
                throw new WalletNotFoundException();
            }
            throw new InsufficientFundsException();
        }
    }

    public WalletBalanceResponse getBalance(UUID id) {
        var wallet = repository.findById(id)
                .orElseThrow(WalletNotFoundException::new);

        return new WalletBalanceResponse(id, wallet.getBalance());
    }
}
