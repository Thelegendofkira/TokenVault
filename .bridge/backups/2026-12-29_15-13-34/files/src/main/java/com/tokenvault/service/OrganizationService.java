package com.tokenvault.service;

import com.tokenvault.domain.Organization;
import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.Wallet;
import com.tokenvault.dto.OrgSummaryResponse;
import com.tokenvault.exception.ResourceNotFoundException;
import com.tokenvault.repository.OrganizationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationService(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    @Transactional(readOnly = true)
    public OrgSummaryResponse getOrganizationSummary(String organizationId) {
        // Query #1: Load the Organization
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found: " + organizationId));

        long totalAvailableMicros = 0L;
        long totalReservedMicros = 0L;
        long totalReservationReservedMicros = 0L;
        long totalReservationSettledMicros = 0L;
        int reservationCount = 0;

        // Query #2: Lazily load all Wallets for this Organization
        List<Wallet> wallets = organization.getWallets();
        for (Wallet wallet : wallets) {
            totalAvailableMicros += wallet.getAvailableMicros();
            totalReservedMicros += wallet.getReservedMicros();

            // Queries #3 .. #(2 + N): Lazily load Reservations ONE WALLET AT A TIME (N+1 Problem!)
            List<Reservation> reservations = wallet.getReservations();
            for (Reservation reservation : reservations) {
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