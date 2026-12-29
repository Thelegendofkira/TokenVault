package com.tokenvault;

import com.tokenvault.domain.Organization;
import com.tokenvault.domain.Reservation;
import com.tokenvault.domain.Wallet;
import com.tokenvault.repository.OrganizationRepository;
import com.tokenvault.repository.ReservationRepository;
import com.tokenvault.repository.WalletRepository;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class OrgSummaryNPlusOneTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Test
    void shouldLoadOrgSummaryInSingleSqlSelectWithLeftJoinFetch() throws Exception {
        String orgId = "org-nplus1-fixed-" + UUID.randomUUID();
        int walletCount = 15;
        int reservationsPerWallet = 5;
        long initialWalletBalance = 1_000_000L; // $1.00
        long reservationAmount = 100_000L;      // $0.10

        // Seed 1 Organization with 15 Wallets, each having 5 Reservations (75 total)
        Organization org = organizationRepository.save(new Organization(orgId, "N+1 Fixed Demo Org"));

        for (int w = 1; w <= walletCount; w++) {
            Wallet wallet = new Wallet(orgId + "-wallet-" + w, org, initialWalletBalance);
            for (int r = 1; r <= reservationsPerWallet; r++) {
                wallet.reserve(reservationAmount);
            }
            walletRepository.save(wallet);

            for (int r = 1; r <= reservationsPerWallet; r++) {
                Reservation reservation = new Reservation(
                        orgId + "-w" + w + "-res-" + r,
                        wallet,
                        reservationAmount
                );
                reservationRepository.save(reservation);
            }
        }

        // Enable & clear Hibernate statistics right before the single GET request
        SessionFactory sessionFactory = entityManagerFactory.unwrap(SessionFactory.class);
        Statistics stats = sessionFactory.getStatistics();
        stats.setStatisticsEnabled(true);
        stats.clear();

        System.out.println("\n================ START: GET /v1/orgs/" + orgId + "/summary ================");

        mockMvc.perform(get("/v1/orgs/{id}/summary", orgId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.organizationId").value(orgId))
                .andExpect(jsonPath("$.organizationName").value("N+1 Fixed Demo Org"))
                .andExpect(jsonPath("$.walletCount").value(walletCount))
                .andExpect(jsonPath("$.reservationCount").value(walletCount * reservationsPerWallet))
                .andExpect(jsonPath("$.totalAvailableMicros").value(walletCount * (initialWalletBalance - reservationsPerWallet * reservationAmount)))
                .andExpect(jsonPath("$.totalReservedMicros").value(walletCount * reservationsPerWallet * reservationAmount))
                .andExpect(jsonPath("$.totalReservationReservedMicros").value(walletCount * reservationsPerWallet * reservationAmount))
                .andExpect(jsonPath("$.totalReservationSettledMicros").value(0L));

        long preparedStatements = stats.getPrepareStatementCount();

        System.out.println("================= END: GET /v1/orgs/" + orgId + "/summary =================");
        System.out.println("Total SQL statements executed for 1 GET request: " + preparedStatements);
        System.out.println("(Expected: 1 single SELECT with JOIN FETCH + LEFT JOIN FETCH)\n");

        assertEquals(
                1L,
                preparedStatements,
                "Expected exactly 1 SQL SELECT statement with LEFT JOIN FETCH, but got: " + preparedStatements
        );
    }
}