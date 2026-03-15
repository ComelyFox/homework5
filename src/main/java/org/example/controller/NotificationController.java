package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.email.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final EmailService emailService;

    @PostMapping("/account-created")
    public ResponseEntity<String> sendAccountCreated(@RequestParam String email) {
        emailService.sendAccountCreatedEmail(email);
        return ResponseEntity.ok("Email отправлен");
    }

    @PostMapping("/account-deleted")
    public ResponseEntity<String> sendAccountDeleted(@RequestParam String email) {
        emailService.sendAccountDeletedEmail(email);
        return ResponseEntity.ok("Email отправлен");
    }
}