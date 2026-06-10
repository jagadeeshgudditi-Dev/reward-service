package com.retailer.rewards.service;

import com.retailer.rewards.dto.CustomerRewardResponse;
import com.retailer.rewards.dto.MonthlyReward;
import com.retailer.rewards.entity.Customer;
import com.retailer.rewards.entity.Transaction;
import com.retailer.rewards.exception.CustomerNotFoundException;
import com.retailer.rewards.repository.CustomerRepository;
import com.retailer.rewards.repository.TransactionRepository;
import com.retailer.rewards.util.RewardCalculator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Implementation of RewardService.
 * Calculates monthly and total reward points for customers
 * based on transactions in a configurable time window.
 */
@Service
public class RewardServiceImpl implements RewardService {

    @Value("${rewards.calculation.months}")
    private int calculationMonths;

    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    public RewardServiceImpl(CustomerRepository customerRepository,
                             TransactionRepository transactionRepository) {
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CustomerRewardResponse getRewardsForCustomer(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(customerId));
        return buildRewardResponse(customer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CustomerRewardResponse> getRewardsForAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream()
                .map(this::buildRewardResponse)
                .collect(Collectors.toList());
    }

    /**
     * Builds the reward response for a single customer.
     *
     * @param customer the customer entity
     * @return populated CustomerRewardResponse DTO
     */
    private CustomerRewardResponse buildRewardResponse(Customer customer) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusMonths(calculationMonths).withDayOfMonth(1);

        List<Transaction> transactions = transactionRepository
                .findByCustomerIdAndTxnDateBetween(customer.getId(), startDate, endDate);

        // Group transactions by month
        Map<String, Integer> monthlyPointsMap = new LinkedHashMap<>();
        for (Transaction txn : transactions) {
            String month = txn.getTxnDate()
                    .getMonth()
                    .getDisplayName(TextStyle.FULL, Locale.ENGLISH)
                    .toUpperCase();
            int pts = RewardCalculator.calculate(txn.getAmount());
            monthlyPointsMap.merge(month, pts, Integer::sum);
        }

        List<MonthlyReward> monthlyRewards = monthlyPointsMap.entrySet().stream()
                .map(e -> new MonthlyReward(e.getKey(), e.getValue()))
                .collect(Collectors.toList());

        int totalPoints = monthlyRewards.stream()
                .mapToInt(MonthlyReward::getPoints)
                .sum();

        return new CustomerRewardResponse(
                customer.getId(),
                customer.getName(),
                monthlyRewards,
                totalPoints
        );
    }
}