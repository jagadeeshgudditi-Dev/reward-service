package com.retailer.rewards.util;

/**
 * Utility class for calculating reward points based on transaction amount.
 *
 * Rules:
 *  - 2 points per dollar spent over $100
 *  - 1 point per dollar spent between $50 and $100
 */
public class RewardCalculator {

    private RewardCalculator() {
        // Utility class — no instantiation
    }

    /**
     * Calculates reward points for a given transaction amount.
     *
     * @param amount the transaction amount in dollars
     * @return the reward points earned
     */
    public static int calculate(double amount) {
        int points = 0;
        if (amount > 100) {
            points += (int)(amount - 100) * 2;
            points += 50; // 1 point each for $50–$100
        } else if (amount > 50) {
            points += (int)(amount - 50);
        }
        return points;
    }
}