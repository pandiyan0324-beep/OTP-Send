package com.example.reactiveotp.service;

import com.example.reactiveotp.model.User;
import com.example.reactiveotp.repository.UserRepository;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class OtpService {

    private final UserRepository userRepository;

    public OtpService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // This method just logs and returns success so frontend can proceed.
    public Mono<String> sendOtp(String phone) {
        System.out.println("📱 Request received to send OTP to: " + phone);
        return Mono.just("OTP send request accepted");
    }

    // Verify idToken from Firebase and then save user in DB
    public Mono<String> verifyOtp(String idToken) {
        return Mono.fromCallable(() -> {
                    FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(idToken);
                    System.out.println("✅ OTP verified for UID: " + decodedToken.getUid());
                    return decodedToken;
                })
                .flatMap(decoded -> {
                	String phoneNumber = (String) decoded.getClaims().get("phone_number");

                	if (phoneNumber == null) {
                	    phoneNumber = "UNKNOWN";
                	}


                    User user = new User(null, phoneNumber, LocalDateTime.now());
                    return userRepository.save(user)
                            .thenReturn("OTP verified and user saved with phone: " + phoneNumber);
                });
    }
}
