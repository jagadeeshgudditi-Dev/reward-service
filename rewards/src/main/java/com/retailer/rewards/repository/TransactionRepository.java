package com.retailer.rewards.repository;

import com.retailer.rewards.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository for Transaction entity operations.
 */
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    /**
     * Finds all transactions for a customer within a given date range.
     */
    List<Transaction> findByCustomerIdAndTxnDateBetween(
            Long customerId, LocalDate startDate, LocalDate endDate);

    /**
     * Finds all transactions within a given date range across all customers.
     */
    List<Transaction> findByTxnDateBetween(LocalDate startDate, LocalDate endDate);
}