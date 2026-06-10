package com.retailer.rewards;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration tests for RewardController.
 * Loads full Spring context with H2 in-memory database.
 */
@SpringBootTest
@AutoConfigureMockMvc
class RewardControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    // ──────────────────────────────────────────────
    // GET /api/rewards/{customerId}
    // ──────────────────────────────────────────────

    @Test
    @DisplayName("GET /api/rewards/101 - valid customer returns 200 with rewards")
    void testGetCustomerRewards_success() throws Exception {
        mockMvc.perform(get("/api/rewards/101")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerId").value(101))
                .andExpect(jsonPath("$.customerName").value("Seshadri"))
                .andExpect(jsonPath("$.monthlyRewards").isArray())
                .andExpect(jsonPath("$.totalPoints").isNumber());
    }

    @Test
    @DisplayName("GET /api/rewards/999 - invalid customer returns 404")
    void testGetCustomerRewards_notFound() throws Exception {
        mockMvc.perform(get("/api/rewards/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }

    // ──────────────────────────────────────────────
    // GET /api/rewards/allCustomers
    // ──────────────────────────────────────────────

    @Test
    @DisplayName("GET /api/rewards/allCustomers - returns list of all customers")
    void testGetAllCustomersRewards_success() throws Exception {
        mockMvc.perform(get("/api/rewards/allCustomers")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].customerId").exists())
                .andExpect(jsonPath("$[0].totalPoints").isNumber());
    }

    // ──────────────────────────────────────────────
    // Edge cases
    // ──────────────────────────────────────────────

    @Test
    @DisplayName("GET /api/rewards/abc - non-numeric ID returns 400")
    void testGetCustomerRewards_invalidIdFormat() throws Exception {
        mockMvc.perform(get("/api/rewards/abc")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}