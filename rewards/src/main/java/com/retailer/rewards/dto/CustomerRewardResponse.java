package com.retailer.rewards.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

/**
 * DTO representing the full rewards summary for a customer.
 */
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CustomerRewardResponse {
    private Long customerId;
    private String customerName;
    private List<MonthlyReward> monthlyRewards;
    private int totalPoints;
}