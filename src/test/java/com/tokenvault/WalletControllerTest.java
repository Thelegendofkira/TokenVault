package com.tokenvault;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class WalletControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateWalletReserveAndSettleWithRefund() throws Exception {
        mockMvc.perform(post("/v1/wallets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"walletId": "wallet-happy-1", "initialBalanceMicros": 10000000}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.walletId").value("wallet-happy-1"))
                .andExpect(jsonPath("$.organizationId").value("default-org"))
                .andExpect(jsonPath("$.availableBalanceMicros").value(10_000_000L))
                .andExpect(jsonPath("$.reservedBalanceMicros").value(0L));

        MvcResult reserveResult = mockMvc.perform(post("/v1/reserve")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"walletId": "wallet-happy-1", "amountMicros": 3000000}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.reservationId").isNotEmpty())
                .andExpect(jsonPath("$.availableBalanceMicros").value(7_000_000L))
                .andExpect(jsonPath("$.totalReservedBalanceMicros").value(3_000_000L))
                .andExpect(jsonPath("$.status").value("RESERVED"))
                .andReturn();

        JsonNode reserveJson = objectMapper.readTree(reserveResult.getResponse().getContentAsString());
        String reservationId = reserveJson.get("reservationId").asText();

        mockMvc.perform(post("/v1/settle")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"reservationId": "%s", "actualAmountMicros": 2250000}
                                """.formatted(reservationId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.settledAmountMicros").value(2_250_000L))
                .andExpect(jsonPath("$.refundedAmountMicros").value(750_000L))
                .andExpect(jsonPath("$.availableBalanceMicros").value(7_750_000L))
                .andExpect(jsonPath("$.totalReservedBalanceMicros").value(0L))
                .andExpect(jsonPath("$.status").value("SETTLED"));
    }

    @Test
    void shouldReturn400ForBlankIdOrNegativeAmount() throws Exception {
        mockMvc.perform(post("/v1/wallets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"walletId": "   ", "initialBalanceMicros": -500}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.fieldErrors.walletId").exists())
                .andExpect(jsonPath("$.fieldErrors.initialBalanceMicros").exists());
    }

    @Test
    void shouldReturn402WhenInsufficientFunds() throws Exception {
        mockMvc.perform(post("/v1/wallets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"walletId": "wallet-low-1", "initialBalanceMicros": 1000000}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/v1/reserve")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"walletId": "wallet-low-1", "amountMicros": 2000000}
                                """))
                .andExpect(status().isPaymentRequired())
                .andExpect(jsonPath("$.status").value(402))
                .andExpect(jsonPath("$.error").value("Payment Required"));
    }

    @Test
    void shouldReturn404WhenWalletOrReservationNotFound() throws Exception {
        mockMvc.perform(post("/v1/reserve")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"walletId": "does-not-exist", "amountMicros": 100000}
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"));

        mockMvc.perform(post("/v1/settle")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"reservationId": "missing-res-id", "actualAmountMicros": 100000}
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}