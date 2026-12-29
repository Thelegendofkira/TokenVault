package com.tokenvault.service;

import com.tokenvault.domain.LedgerEntry;
import com.tokenvault.event.CreditSettledEvent;
import com.tokenvault.repository.LedgerEntryRepository;
import com.tokenvault.repository.ProcessedEventRepository;
import com.tokenvault.repository.WalletSpendAnalyticsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class LedgerProcessingService {

    private static final Logger log = LoggerFactory.getLogger(LedgerProcessingService.class);

    private final ProcessedEventRepository processedEventRepository;
    private final LedgerEntryRepository ledgerEntryRepository;
    private final WalletSpendAnalyticsRepository walletSpendAnalyticsRepository;

    public LedgerProcessingService(
            ProcessedEventRepository processedEventRepository,
            LedgerEntryRepository ledgerEntryRepository,
            WalletSpendAnalyticsRepository walletSpendAnalyticsRepository
    ) {
        this.processedEventRepository = processedEventRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
        this.walletSpendAnalyticsRepository = walletSpendAnalyticsRepository;
    }

    @Transactional
    public boolean processCreditSettled(CreditSettledEvent event) {
        Instant now = Instant.now();
        int inserted = processedEventRepository.insertIfNotExists(event.eventId(), now);
        if (inserted == 0) {
            log.info("Skipping duplicate CreditSettledEvent eventId={}", event.eventId());
            return false;
        }

        LedgerEntry entry = new LedgerEntry(
                UUID.randomUUID().toString(),
                event.eventId(),
                event.reservationId(),
                event.walletId(),
                event.actualAmountMicros(),
                "CREDIT_SETTLED"
        );
        ledgerEntryRepository.save(entry);
        walletSpendAnalyticsRepository.incrementSpend(event.walletId(), event.actualAmountMicros(), now);
        return true;
    }
}