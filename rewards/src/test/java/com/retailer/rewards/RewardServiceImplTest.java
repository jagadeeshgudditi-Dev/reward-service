package com.retailer.rewards;
import com.retailer.rewards.dto.CustomerRewardResponse;
import com.retailer.rewards.entity.Customer;
import com.retailer.rewards.entity.Transaction;
import com.retailer.rewards.exception.CustomerNotFoundException;
import com.retailer.rewards.repository.CustomerRepository;
import com.retailer.rewards.repository.TransactionRepository;
import com.retailer.rewards.service.RewardServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

/**
 * Unit tests for RewardServiceImpl.
 * Repositories are mocked — no DB involved.
 */
@ExtendWith(MockitoExtension.class)
class RewardServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private RewardServiceImpl rewardService;

    @BeforeEach
    void setUp() {
        // Inject the @Value field manually for unit tests
        ReflectionTestUtils.setField(rewardService, "calculationMonths", 3);
    }

    // ──────────────────────────────────────────────
    // Positive scenarios
    // ──────────────────────────────────────────────

    @Test
    @DisplayName("Valid customer - should return correct monthly and total points")
    void testGetRewardsForCustomer_success() {
        Customer customer = new Customer(101L, "Seshadri");
        List<Transaction> txns = List.of(
                new Transaction(1L, 101L, 120.0, LocalDate.now().minusMonths(1)),
                new Transaction(2L, 101L, 75.0,  LocalDate.now().minusMonths(2))
        );

        when(customerRepository.findById(101L)).thenReturn(Optional.of(customer));
        when(transactionRepository.findByCustomerIdAndTxnDateBetween(
                eq(101L), any(), any())).thenReturn(txns);

        CustomerRewardResponse response = rewardService.getRewardsForCustomer(101L);

        assertNotNull(response);
        assertEquals("Seshadri", response.getCustomerName());
        assertEquals(90 + 25, response.getTotalPoints()); // 120→90, 75→25
        assertEquals(2, response.getMonthlyRewards().size());
    }

    @Test
    @DisplayName("All customers - should return list with reward summaries")
    void testGetRewardsForAllCustomers_success() {
        List<Customer> customers = List.of(
                new Customer(101L, "Seshadri"),
                new Customer(102L, "Raju")
        );

        when(customerRepository.findAll()).thenReturn(customers);
        when(transactionRepository.findByCustomerIdAndTxnDateBetween(
                any(), any(), any())).thenReturn(List.of());

        List<CustomerRewardResponse> responses =
                rewardService.getRewardsForAllCustomers();

        assertEquals(2, responses.size());
    }

    // ──────────────────────────────────────────────
    // Edge-case scenarios
    // ──────────────────────────────────────────────

    @Test
    @DisplayName("Customer with no transactions - should return 0 total points")
    void testGetRewardsForCustomer_noTransactions() {
        Customer customer = new Customer(101L, "Seshadri");

        when(customerRepository.findById(101L)).thenReturn(Optional.of(customer));
        when(transactionRepository.findByCustomerIdAndTxnDateBetween(
                eq(101L), any(), any())).thenReturn(List.of());

        CustomerRewardResponse response = rewardService.getRewardsForCustomer(101L);

        assertEquals(0, response.getTotalPoints());
        assertTrue(response.getMonthlyRewards().isEmpty());
    }

    @Test
    @DisplayName("Transaction amount below $50 - should contribute 0 points")
    void testGetRewards_amountBelow50() {
        Customer customer = new Customer(101L, "Seshadri");
        List<Transaction> txns = List.of(
                new Transaction(1L, 101L, 30.0, LocalDate.now().minusMonths(1))
        );

        when(customerRepository.findById(101L)).thenReturn(Optional.of(customer));
        when(transactionRepository.findByCustomerIdAndTxnDateBetween(
                eq(101L), any(), any())).thenReturn(txns);

        CustomerRewardResponse response = rewardService.getRewardsForCustomer(101L);

        assertEquals(0, response.getTotalPoints());
    }

    // ──────────────────────────────────────────────
    // Negative / Exception scenarios
    // ──────────────────────────────────────────────

    @Test
    @DisplayName("Invalid customerId - should throw CustomerNotFoundException")
    void testGetRewardsForCustomer_notFound() {
        when(customerRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(CustomerNotFoundException.class,
                () -> rewardService.getRewardsForCustomer(999L));
    }

    @Test
    @DisplayName("Empty customer list - should return empty list")
    void testGetRewardsForAllCustomers_empty() {
        when(customerRepository.findAll()).thenReturn(List.of());

        List<CustomerRewardResponse> responses =
                rewardService.getRewardsForAllCustomers();

        assertTrue(responses.isEmpty());
    }
}