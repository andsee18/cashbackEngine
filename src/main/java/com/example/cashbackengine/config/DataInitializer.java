package com.example.cashbackengine.config;

import com.example.cashbackengine.model.Account;
import com.example.cashbackengine.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final AccountRepository accountRepository;

    @Bean
    CommandLineRunner initAccounts() {
        return args -> {
            if (accountRepository.count() == 0) {
                accountRepository.save(Account.builder()
                        .owner("Иван")
                        .balance(new BigDecimal("10000.00"))
                        .build());
                accountRepository.save(Account.builder()
                        .owner("Ольга")
                        .balance(new BigDecimal("5000.00"))
                        .build());
            }
        };
    }
}

