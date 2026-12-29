package com.tokenvault;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.tokenvault.config.KafkaConfig;
import com.tokenvault.domain.Organization;
import com.tokenvault.domain.OutboxEvent;
import com.tokenvault.domain.OutboxStatus;
import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.ReservationStatus;
import com.tokenvault.domain.Wallet;
import com.tokenvault.dto.CreateWalletRequest;
import com.tokenvault.dto.SettleRequest;
import com.tokenvault.dto.SettleResponse;
import com.tokenvault.dto.WalletResponse;
import com.tokenvault.exception.BadRequestException;
import com.tokenvault.exception.InsufficientFundsException;
import com.tokenvault.exception.ResourceNotFoundException;
import com.tokenvault.repository.OrganizationRepository;
import com.tokenvault.repository.OutboxEventRepository;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import com.tokenvault.service.ReservationStrategy;
import com.tokenvault.service.WalletService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WalletServiceUnitTest {

    @Mock
    private OrganizationRepository organizationRepository;

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private OutboxEventRepository outboxEventRepository;

    @Mock
    private ReservationStrategy reservationStrategy;

    private WalletService walletService;

    @BeforeEach
    void setUp() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        walletService = new WalletService(
                organizationRepository,
                walletRepository,
                reservationRepository,
                outboxEventRepository,
                reservationStrategy,
                objectMapper
        );
    }

    @Test
    void shouldCreateWalletForDefaultOrganization() {
        Organization defaultOrg = new Organization("default-org", "Default Organization");
        when(walletRepository.existsById("w-1")).thenReturn(false);
        when(organizationRepository.findById("default-org")).thenReturn(Optional.of(defaultOrg));

        WalletResponse response = walletService.createWallet(new CreateWalletRequest("w-1", null, 5_000_000L));

        assertEquals("w-1", response.walletId());
        assertEquals("default-org", response.organizationId());
        assertEquals(5_000_000L, response.availableBalanceMicros());
        assertEquals(0L, response.reservedBalanceMicros());
        verify(walletRepository).save(any(Wallet.class));
    }

    @Test
    void shouldRejectDuplicateWalletId() {
        when(walletRepository.existsById("w-dup")).thenReturn(true);

        assertThrows(BadRequestException.class,
                () -> walletService.createWallet(new CreateWalletRequest("w-dup", null, 1_000_000L)));
        verify(walletRepository, never()).save(any());
    }

    @Test
    void shouldRejectMissingOrganizationOnCreateWallet() {
        when(walletRepository.existsById("w-2")).thenReturn(false);
        when(organizationRepository.findById("unknown-org")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> walletService.createWallet(new CreateWalletRequest("w-2", "unknown-org", 1_000_000L)));
    }

    @Test
    void shouldSettleWithRefundAndWriteAtomicOutboxEvent() {
        Organization org = new Organization("default-org", "Default Organization");
        Wallet wallet = new Wallet("w-settle", org, 1_000_000L);
        wallet.reserve(300_000L);
        Reservation reservation = new Reservation("res-1", wallet, 300_000L);

        when(reservationRepository.findById("res-1")).thenReturn(Optional.of(reservation));
        when(walletRepository.findByIdForUpdate("w-settle")).thenReturn(Optional.of(wallet));

        SettleResponse response = walletService.settle(new SettleRequest("res-1", 180_000L));

        assertEquals(180_000L, response.settledAmountMicros());
        assertEquals(120_000L, response.refundedAmountMicros());
        assertEquals(820_000L, response.availableBalanceMicros());
        assertEquals(0L, response.totalReservedBalanceMicros());
        assertEquals(ReservationStatus.SETTLED.name(), response.status());

        ArgumentCaptor<OutboxEvent> outboxCaptor = ArgumentCaptor.forClass(OutboxEvent.class);
        verify(outboxEventRepository).save(outboxCaptor.capture());

        OutboxEvent savedOutbox = outboxCaptor.getValue();
        assertEquals(KafkaConfig.TOPIC_CREDIT_SETTLED, savedOutbox.getTopic());
        assertEquals("w-settle", savedOutbox.getPartitionKey());
        assertEquals(OutboxStatus.UNSENT, savedOutbox.getStatus());
    }

    @Test
    void shouldRejectSettlingExpiredReservation() {
        Organization org = new Organization("default-org", "Default Organization");
        Wallet wallet = new Wallet("w-exp", org, 1_000_000L);
        Reservation reservation = new Reservation("res-exp", wallet, 200_000L);
        reservation.markExpired();

        when(reservationRepository.findById("res-exp")).thenReturn(Optional.of(reservation));

        assertThrows(BadRequestException.class,
                () -> walletService.settle(new SettleRequest("res-exp", 100_000L)));
        verify(outboxEventRepository, never()).save(any());
    }

    @Test
    void shouldRejectSettlementOverageExceedingAvailableFunds() {
        Organization org = new Organization("default-org", "Default Organization");
        Wallet wallet = new Wallet("w-over", org, 250_000L);
        wallet.reserve(200_000L); // available = 50_000
        Reservation reservation = new Reservation("res-over", wallet, 200_000L);

        when(reservationRepository.findById("res-over")).thenReturn(Optional.of(reservation));
        when(walletRepository.findByIdForUpdate("w-over")).thenReturn(Optional.of(wallet));

        assertThrows(InsufficientFundsException.class,
                () -> walletService.settle(new SettleRequest("res-over", 300_000L)));
        verify(outboxEventRepository, never()).save(any());
    }
}