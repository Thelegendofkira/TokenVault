package com.tokenvault.service;

import com.tokenvault.domain.Organization;
import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.Wallet;
import com.tokenvault.dto.OrgSummaryResponse;
import com.tokenvault.exception.ResourceNotFoundException;
import com.tokenvault.repository.OrganizationRepository;
import com.tokenvault.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final WalletRepository walletRepository;

    public OrganizationService(
            OrganizationRepository organizationRepository,
            WalletRepository walletRepository
    ) {
        this.organizationRepository = organizationRepository;
        this.walletRepository = walletRepository;
    }

    @Transactional(readOnly = true)
    public OrgSummaryResponse getOrganizationSummary(String organizationId) {
        // Single SQL SELECT: fetches Organization, all Wallets, and all Reservations together
        List<Wallet> wallets = walletRepository.findAllByOrganizationIdWithReservations(organizationId);

        if (wallets.isEmpty()) {
            Organization organization = organizationRepository.findById(organizationId)
                    .orElseThrow(() -> new ResourceNotFoundException("Organization not found: " + organizationId));
            return new OrgSummaryResponse(
                    organization.getId(),
                    organization.getName(),
                    0,
                    0,
                    0L,
                    0L,
                    0L,
                    0L
            );
        }

        Organization organization = wallets.get(0).getOrganization();

        long totalAvailableMicros = 0L;
        long totalReservedMicros = 0L;
        long totalReservationReservedMicros = 0L;
        long totalReservationSettledMicros = 0L;
        int reservationCount = 0;

        for (Wallet wallet : wallets) {
            totalAvailableMicros += wallet.getAvailableMicros();
            totalReservedMicros += wallet.getReservedMicros();

            for (Reservation reservation : wallet.getReservations()) {
                reservationCount++;
                totalReservationReservedMicros += reservation.getReservedMicros();
                totalReservationSettledMicros += reservation.getSettledMicros();
            }
        }

        return new OrgSummaryResponse(
                organization.getId(),
                organization.getName(),
                wallets.size(),
                reservationCount,
                totalAvailableMicros,
                totalReservedMicros,
                totalReservationReservedMicros,
                totalReservationSettledMicros
        );
    }
}