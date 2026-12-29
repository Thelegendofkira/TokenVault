package com.tokenvault.repository;

import com.tokenvault.domain.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, String> {

    List<LedgerEntry> findByWalletId(String walletId);

    long countByWalletId(String walletId);
}