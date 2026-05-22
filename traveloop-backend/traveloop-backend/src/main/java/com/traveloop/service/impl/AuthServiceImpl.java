package com.traveloop.service.impl;

import com.traveloop.dto.LoginRequest;
import com.traveloop.dto.SignupRequest;
import com.traveloop.entity.Otp;
import com.traveloop.entity.User;
import com.traveloop.repository.OtpRepository;
import com.traveloop.repository.UserRepository;
import com.traveloop.service.AuthService;
import com.traveloop.utils.EmailService;
import com.traveloop.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtil jwtUtil;

    // =========================
    // SIGNUP
    // =========================
    @Override
    public User signup(SignupRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return userRepository.save(user);
    }

    // =========================
    // LOGIN (PASSWORD LOGIN)
    // =========================
    @Override
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getEmail());
    }

    // =========================
    // OTP REQUEST (LOGIN)
    // =========================
    @Override
    public String requestOtp(String email) {

        userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String otp = String.valueOf((int) (Math.random() * 900000) + 100000);

        Otp otpEntity = new Otp();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        otpRepository.findByEmail(email).ifPresent(otpRepository::delete);
        otpRepository.save(otpEntity);

        emailService.sendEmail(
                email,
                "Traveloop OTP",
                "Your OTP is: " + otp + " (valid for 5 minutes)"
        );

        return "OTP sent successfully";
    }

    // =========================
    // OTP VERIFY + JWT
    // =========================
    @Override
    public String verifyOtpAndLogin(String email, String otp) {

        Otp savedOtp = otpRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (savedOtp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!savedOtp.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        otpRepository.delete(savedOtp);

        return jwtUtil.generateToken(email);
    }

    // =========================
    // FORGOT PASSWORD
    // =========================
    @Override
    public void forgotPassword(String email) {

        userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String otp = String.valueOf((int) (Math.random() * 900000) + 100000);

        Otp otpEntity = new Otp();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        otpRepository.findByEmail(email).ifPresent(otpRepository::delete);
        otpRepository.save(otpEntity);

        emailService.sendEmail(
                email,
                "Password Reset OTP",
                "Your OTP is: " + otp + " (valid for 5 minutes)"
        );
    }

    // =========================
    // RESET PASSWORD
    // =========================
    @Override
    public void resetPassword(String email, String otp, String newPassword) {

        Otp savedOtp = otpRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (savedOtp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!savedOtp.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(newPassword);

        userRepository.save(user);

        otpRepository.delete(savedOtp);
    }
}