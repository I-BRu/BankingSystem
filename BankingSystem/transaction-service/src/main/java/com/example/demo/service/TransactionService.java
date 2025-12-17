package com.example.demo.service;

import com.example.demo.client.AccountClient;
import com.example.demo.client.NotificationClient;
import com.example.demo.dto.AccountDto;
import com.example.demo.model.Transaction;
import com.example.demo.repository.TransactionRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class TransactionService {

    private final TransactionRepository repo;
    private final AccountClient accountClient;
    private final NotificationClient notificationClient;

    public TransactionService(TransactionRepository repo, AccountClient accountClient,
                              NotificationClient notificationClient) {
        this.repo = repo;
        this.accountClient = accountClient;
        this.notificationClient = notificationClient;
    }

    @CircuitBreaker(name = "accountService", fallbackMethod = "fallback")
    public Transaction deposit(String accNo, double amount) {

        // Update balance in account service
        accountClient.updateBalance(accNo, amount);

        // Save transaction
        Transaction tx = new Transaction();
        tx.setTransactionId(UUID.randomUUID().toString());
        tx.setType("DEPOSIT");
        tx.setAmount(amount);
        tx.setTimestamp(new Date());
        tx.setStatus("SUCCESS");
        tx.setSourceAccount(accNo);

        repo.save(tx);

        // Notify
        notificationClient.sendNotification(accNo, "Deposit of " + amount + " successful");

        return tx;
    }

    @CircuitBreaker(name = "accountService", fallbackMethod = "fallback")
    public Transaction withdraw(String accNo, double amount) {

        AccountDto account = accountClient.getAccount(accNo);

        if (account.getBalance() < amount)
            throw new RuntimeException("Insufficient balance");

        accountClient.updateBalance(accNo, -amount);

        Transaction tx = new Transaction();
        tx.setTransactionId(UUID.randomUUID().toString());
        tx.setType("WITHDRAW");
        tx.setAmount(amount);
        tx.setTimestamp(new Date());
        tx.setStatus("SUCCESS");
        tx.setSourceAccount(accNo);

        repo.save(tx);

        notificationClient.sendNotification(accNo, "Withdrawal of " + amount + " successful");

        return tx;
    }

    @CircuitBreaker(name = "accountService", fallbackMethod = "fallback")
    public Transaction transfer(String source, String destination, double amount) {

        AccountDto src = accountClient.getAccount(source);
        if (src.getBalance() < amount)
            throw new RuntimeException("Insufficient balance");

        // withdraw
        accountClient.updateBalance(source, -amount);

        // deposit
        accountClient.updateBalance(destination, amount);

        Transaction tx = new Transaction();
        tx.setTransactionId(UUID.randomUUID().toString());
        tx.setType("TRANSFER");
        tx.setAmount(amount);
        tx.setTimestamp(new Date());
        tx.setStatus("SUCCESS");
        tx.setSourceAccount(source);
        tx.setDestinationAccount(destination);

        repo.save(tx);

        notificationClient.sendNotification(source, "Transfer of " + amount + " to " + destination + " successful");
        notificationClient.sendNotification(destination, "Received " + amount + " from " + source);

        return tx;
    }

    // Fallback
    public Transaction fallback(Exception e) {
        System.out.println("Fallback triggered: " + e.getMessage());
        return null;
    }
}
