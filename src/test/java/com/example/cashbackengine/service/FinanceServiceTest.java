package com.example.cashbackengine.service;

import com.example.cashbackengine.model.Account;
import com.example.cashbackengine.repository.AccountRepository;
import com.example.cashbackengine.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FinanceServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private FinanceService financeService;

    private Account account;

    @BeforeEach
    void setUp() {
        account = Account.builder()
                .id(1L)
                .owner("Ivan")
                .balance(new BigDecimal("1000.00"))
                .build();
    }

    @Test
    void makePurchaseShouldApplyFoodCashback() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        financeService.makePurchase(1L, new BigDecimal("100.00"), "FOOD");

        assertEquals(new BigDecimal("905.00"), account.getBalance());
        verify(accountRepository).save(account);
        verify(transactionRepository).save(any());
    }

    @Test
    void makePurchaseShouldThrowWhenInsufficientBalance() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> financeService.makePurchase(1L, new BigDecimal("5000.00"), "CAFE"));

        assertEquals("Недостаточно средств", ex.getMessage());
    }
}
