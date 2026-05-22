//package com.traveloop.service;
//
//import com.traveloop.dto.LoginRequest;
//import com.traveloop.dto.SignupRequest;
//import com.traveloop.dto.ResetPasswordRequest;
//import com.traveloop.entity.User;
//
//public interface AuthService {
//
//    User signup(SignupRequest request);
//
//    String login(LoginRequest request);
//
//    // 🔐 Forgot Password Flow
//    void forgotPassword(String email);
//
//    void resetPassword(String email, String otp, String newPassword);
//}


package com.traveloop.service;

import com.traveloop.dto.LoginRequest;
import com.traveloop.dto.SignupRequest;
import com.traveloop.entity.User;

public interface AuthService {

    // =====================
    // BASIC A
    // =====================
    User signup(SignupRequest request);

    String login(LoginRequest request);

    // =====================
    // OTP LOGIN (JWT FLOW)
    // =====================
    String requestOtp(String email);

    String verifyOtpAndLogin(String email, String otp);

    // =====================
    // FORGOT PASSWORD FLOW
    // =====================
    void forgotPassword(String email);

    void resetPassword(String email, String otp, String newPassword);
}