package com.surjya.Wallet_Service.util;

import jakarta.validation.constraints.DecimalMin;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record WalletOperationRequest(
        @NotNull UUID walletId,
        @NotNull OperationType operationType,
        @NotNull @DecimalMin("0.01") BigDecimal amount
) {}
