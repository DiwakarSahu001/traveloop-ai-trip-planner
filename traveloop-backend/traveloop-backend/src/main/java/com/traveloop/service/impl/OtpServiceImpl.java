package com.traveloop.service.impl;

import com.traveloop.entity.Otp;
import com.traveloop.repository.OtpRepository;
import com.traveloop.service.OtpService;
import com.traveloop.utils.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OtpServiceImpl implements OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    // =========================
    // GENERATE OTP
    // =========================
    @Override
    public String generateOtp(String email) {

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        Otp otpEntity = new Otp();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        // remove old OTP if exists
        otpRepository.findByEmail(email)
                .ifPresent(otpRepository::delete);

        otpRepository.save(otpEntity);

        emailService.sendEmail(
                email,
                "Traveloop OTP",
                "Your OTP is: " + otp + " (valid for 5 minutes)"
        );

        return "OTP sent successfully";
    }

    // =========================
    // VERIFY OTP
    // =========================
    @Override
    public String verifyOtp(String email, String otp) {

        Otp savedOtp = otpRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (savedOtp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!savedOtp.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        otpRepository.delete(savedOtp);

        return "OTP verified successfully";
    }
}