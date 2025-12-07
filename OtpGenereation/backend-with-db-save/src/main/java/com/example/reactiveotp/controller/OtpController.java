package com.example.reactiveotp.controller;

import com.example.reactiveotp.model.PhoneRequest;
import com.example.reactiveotp.model.TokenRequest;
import com.example.reactiveotp.service.OtpService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/otp")
public class OtpController {

    private final OtpService otpService;

    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    @PostMapping("/send")
    public Mono<ResponseEntity<String>> sendOtp(@Valid @RequestBody PhoneRequest request) {
        return otpService.sendOtp(request.getPhone())
                .map(msg -> ResponseEntity.ok("OTP sent successfully"))
                .onErrorResume(e -> {
                    e.printStackTrace();
                    return Mono.just(ResponseEntity.status(500).body("Error sending OTP: " + e.getMessage()));
                });
    }

    @PostMapping("/verify")
    public Mono<ResponseEntity<String>> verifyOtp(@Valid @RequestBody TokenRequest tokenRequest) {
        return otpService.verifyOtp(tokenRequest.getIdToken())
                .map(msg -> ResponseEntity.ok(msg))
                .onErrorResume(e -> {
                    e.printStackTrace();
                    return Mono.just(ResponseEntity.status(500).body("Verification failed: " + e.getMessage()));
                });
    }
}
