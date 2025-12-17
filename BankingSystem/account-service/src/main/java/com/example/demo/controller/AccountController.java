package com.example.demo.controller;


import com.example.demo.model.Account;
import com.example.demo.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    // POST /api/accounts
    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        return ResponseEntity.ok(service.createAccount(account));
    }

    // GET /api/accounts/{accNo}
    @GetMapping("/{accNo}")
    public ResponseEntity<?> getAccount(@PathVariable String accNo) {
        return service.getByAccNo(accNo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/accounts/{accNo}/balance
    @PutMapping("/{accNo}/balance")
    public ResponseEntity<Account> updateBalance(
            @PathVariable String accNo,
            @RequestParam Double balance
    ) {
        return ResponseEntity.ok(service.updateBalance(accNo, balance));
    }

    // PUT /api/accounts/{accNo}/status
    @PutMapping("/{accNo}/status")
    public ResponseEntity<Account> updateStatus(
            @PathVariable String accNo,
            @RequestParam String status
    ) {
        return ResponseEntity.ok(service.updateStatus(accNo, status));
    }
}
