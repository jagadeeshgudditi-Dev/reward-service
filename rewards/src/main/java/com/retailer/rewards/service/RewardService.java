package com.retailer.rewards.service;

import com.retailer.rewards.dto.CustomerRewardResponse;
import java.util.List;

/**
 * Service interface for reward calculation operations.
 */
public interface RewardService {

    /**
     * Calculates rewards for a specific customer.
     *
     * @param customerId the customer's ID
     * @return reward summary for the customer
     */
    CustomerRewardResponse getRewardsForCustomer(Long customerId);

    /**
     * Calculates rewards for all active customers.
     *
     * @return list of reward summaries for all customers
     */
    List<CustomerRewardResponse> getRewardsForAllCustomers();
}