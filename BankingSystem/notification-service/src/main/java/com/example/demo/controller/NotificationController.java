

package com.example.demo.controller;

import com.example.demo.dto.NotificationRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @PostMapping("/send")
    public String sendNotification(@RequestBody NotificationRequest req) {
        log.info("NOTIFICATION SENT TO {} >> {}", req.getAccount(), req.getMessage());
        return "SENT";
    }
}
