package com.traveloop.service;

public interface OtpService {

    String generateOtp(String email);

    String verifyOtp(String email, String otp);
}