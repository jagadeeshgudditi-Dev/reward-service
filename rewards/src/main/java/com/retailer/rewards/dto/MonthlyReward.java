package com.retailer.rewards.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


/**
 * DTO representing reward points earned in a single month.
 */
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyReward {
    private String month;
    private int points;
}