package com.surjya.Wallet_Service.repository;

import com.surjya.Wallet_Service.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.UUID;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, UUID> {

    @Modifying
    @Query("""
        UPDATE Wallet w
        SET w.balance = w.balance + :amount,
            w.updatedAt = CURRENT_TIMESTAMP
        WHERE w.id = :id
    """)
    int deposit(@Param("id") UUID id, @Param("amount") BigDecimal amount);

    @Modifying
    @Query("""
        UPDATE Wallet w
        SET w.balance = w.balance - :amount,
            w.updatedAt = CURRENT_TIMESTAMP
        WHERE w.id = :id
          AND w.balance >= :amount
    """)
    int withdraw(@Param("id") UUID id, @Param("amount") BigDecimal amount);
}
