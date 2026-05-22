package com.traveloop.controller;

import com.traveloop.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/otp")
public class OtpController {

    @Autowired
    private OtpService otpService;

    // 📧 Send OTP
    @PostMapping("/send")
    public String sendOtp(@RequestParam String email) {
        return otpService.generateOtp(email);
    }

    // 🔐 Verify OTP
    @PostMapping("/verify")
    public String verifyOtp(@RequestParam String email,
                            @RequestParam String otp) {
        return otpService.verifyOtp(email, otp);
    }
}