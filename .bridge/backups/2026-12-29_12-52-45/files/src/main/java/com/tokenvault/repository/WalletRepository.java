package com.tokenvault.repository;

import com.tokenvault.domain.Wallet;

import java.util.Optional;

public interface WalletRepository {

    Wallet save(Wallet wallet);

    Optional<Wallet> findById(String walletId);

    boolean existsById(String walletId);
}