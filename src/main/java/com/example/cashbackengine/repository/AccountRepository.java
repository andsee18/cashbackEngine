package com.example.cashbackengine.repository;

import com.example.cashbackengine.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}

