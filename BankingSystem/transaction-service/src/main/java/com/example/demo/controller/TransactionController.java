package com.example.demo.controller;

import com.example.demo.model.Transaction;
import com.example.demo.service.TransactionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/deposit")
    public Transaction deposit(@RequestParam String accNo, @RequestParam double amount) {
        return service.deposit(accNo, amount);
    }

    @PostMapping("/withdraw")
    public Transaction withdraw(@RequestParam String accNo, @RequestParam double amount) {
        return service.withdraw(accNo, amount);
    }

    @PostMapping("/transfer")
    public Transaction transfer(
            @RequestParam String source,
            @RequestParam String destination,
            @RequestParam double amount) {
        return service.transfer(source, destination, amount);
    }
}
