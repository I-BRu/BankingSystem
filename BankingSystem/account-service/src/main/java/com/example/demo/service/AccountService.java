package com.example.demo.service;



import com.example.demo.model.Account;
import com.example.demo.Repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account createAccount(Account account) {
        return repository.save(account);
    }

    public Optional<Account> getByAccNo(String accNo) {
        return repository.findByAccountNumber(accNo);
    }

    public Account updateBalance(String accNo, Double newBalance) {
        Account acc = repository.findByAccountNumber(accNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        acc.setBalance(newBalance);
        return repository.save(acc);
    }

    public Account updateStatus(String accNo, String status) {
        Account acc = repository.findByAccountNumber(accNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        acc.setStatus(status);
        return repository.save(acc);
    }
}
