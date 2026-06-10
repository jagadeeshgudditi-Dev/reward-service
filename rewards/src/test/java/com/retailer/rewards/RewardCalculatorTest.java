package com.retailer.rewards;

import com.retailer.rewards.util.RewardCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for RewardCalculator utility.
 * Covers positive, negative, edge-case scenarios.
 */
class RewardCalculatorTest {

    @Test
    @DisplayName("Amount over $100 - should earn 2x above 100 + 50 points")
    void testAmountOver100() {
        // $120 = 2*20 + 1*50 = 90
        assertEquals(90, RewardCalculator.calculate(120));
    }

    @Test
    @DisplayName("Amount exactly $100 - should earn 50 points")
    void testAmountExactly100() {
        // $100 = 1*50 = 50
        assertEquals(50, RewardCalculator.calculate(100));
    }

    @Test
    @DisplayName("Amount between $50 and $100 - should earn 1 point per dollar above 50")
    void testAmountBetween50And100() {
        // $75 = 1*25 = 25
        assertEquals(25, RewardCalculator.calculate(75));
    }

    @Test
    @DisplayName("Amount exactly $50 - should earn 0 points")
    void testAmountExactly50() {
        assertEquals(0, RewardCalculator.calculate(50));
    }

    @Test
    @DisplayName("Amount below $50 - should earn 0 points")
    void testAmountBelow50() {
        assertEquals(0, RewardCalculator.calculate(30));
    }

    @Test
    @DisplayName("Amount of $0 - should earn 0 points")
    void testZeroAmount() {
        assertEquals(0, RewardCalculator.calculate(0));
    }

    @Test
    @DisplayName("Large amount - should calculate correctly")
    void testLargeAmount() {
        // $200 = 2*100 + 1*50 = 250
        assertEquals(250, RewardCalculator.calculate(200));
    }
}