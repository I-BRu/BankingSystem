package com.example.demo.client;

import com.example.demo.dto.AccountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "account-service")
public interface AccountClient {

    @PutMapping("/api/accounts/{accNo}/balance")
    String updateBalance(@PathVariable String accNo, @RequestParam double balance);

    @GetMapping("/api/accounts/{accNo}")
    AccountDto getAccount(@PathVariable String accNo);
}
