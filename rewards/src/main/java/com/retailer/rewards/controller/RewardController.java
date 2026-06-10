package com.retailer.rewards.controller;

import com.retailer.rewards.dto.CustomerRewardResponse;
import com.retailer.rewards.service.RewardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * REST controller exposing reward calculation endpoints.
 *
 * Endpoints:
 *  GET /api/rewards/{customerId}       - rewards for a specific customer
 *  GET /api/rewards/allCustomers       - rewards for all customers
 */
@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    /**
     * Retrieves reward points for a specific customer.
     *
     * @param customerId the ID of the customer
     * @return reward summary or 404 if not found
     */
    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerRewardResponse> getCustomerRewards(
            @PathVariable Long customerId) {
        return ResponseEntity.ok(rewardService.getRewardsForCustomer(customerId));
    }

    /**
     * Retrieves reward points for all customers.
     *
     * @return list of reward summaries
     */
    @GetMapping("/allCustomers")
    public ResponseEntity<List<CustomerRewardResponse>> getAllCustomersRewards() {
        return ResponseEntity.ok(rewardService.getRewardsForAllCustomers());
    }
}