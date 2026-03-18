package com.example.cashbackengine.service;

import com.example.cashbackengine.model.Account;
import com.example.cashbackengine.model.Transaction;
import com.example.cashbackengine.repository.AccountRepository;
import com.example.cashbackengine.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FinanceService {

    private static final BigDecimal FOOD_RATE = new BigDecimal("0.05");
    private static final BigDecimal CAFE_RATE = new BigDecimal("0.10");
    private static final BigDecimal DEFAULT_RATE = new BigDecimal("0.01");

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Transactional
    public void makePurchase(Long accountId, BigDecimal amount, String category) {
        BigDecimal normalizedAmount = amount.setScale(2, RoundingMode.HALF_UP);

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Счет не найден"));

        if (account.getBalance().compareTo(normalizedAmount) < 0) {
            throw new RuntimeException("Недостаточно средств");
        }

        BigDecimal cashback = normalizedAmount.multiply(resolveRate(category))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal newBalance = account.getBalance()
                .subtract(normalizedAmount)
                .add(cashback)
                .setScale(2, RoundingMode.HALF_UP);

        account.setBalance(newBalance);
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .account(account)
                .amount(normalizedAmount)
                .category(normalizeCategory(category))
                .createdAt(LocalDateTime.now())
                .build();

        transactionRepository.save(transaction);
    }

    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Transaction> getRecentTransactions() {
        return transactionRepository.findTop20ByOrderByCreatedAtDesc();
    }

    private BigDecimal resolveRate(String category) {
        String normalized = normalizeCategory(category);
        return switch (normalized) {
            case "FOOD" -> FOOD_RATE;
            case "CAFE" -> CAFE_RATE;
            default -> DEFAULT_RATE;
        };
    }

    private String normalizeCategory(String category) {
        if (category == null || category.isBlank()) {
            return "OTHER";
        }
        return category.trim().toUpperCase();
    }
}

