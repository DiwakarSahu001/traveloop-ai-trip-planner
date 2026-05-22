//package com.traveloop.controller;
//
//import com.traveloop.dto.LoginRequest;
//import com.traveloop.dto.ResetPasswordRequest;
//import com.traveloop.dto.SignupRequest;
//import com.traveloop.entity.User;
//import com.traveloop.service.AuthService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/auth")
//public class AuthController {
//
//    @Autowired
//    private AuthService authService;
//
//    // =====================
//    // SIGNUP
//    // =====================
//    @PostMapping("/signup")
//    public User signup(@RequestBody SignupRequest request) {
//        return authService.signup(request);
//    }
//
//    // =====================
//    // LOGIN (JWT)
//    // =====================
//    @PostMapping("/login")
//    public String login(@RequestBody LoginRequest request) {
//        return authService.login(request);
//    }
//
//    // =====================
//    // FORGOT PASSWORD (SEND OTP)
//    // =====================
//    @PostMapping("/forgot-password")
//    public String forgotPassword(@RequestParam String email) {
//        authService.forgotPassword(email);
//        return "OTP sent to email";
//    }
//
//    // =====================
//    // RESET PASSWORD
//    // =====================
//    @PostMapping("/reset-password")
//    public String resetPassword(@RequestBody ResetPasswordRequest request) {
//        authService.resetPassword(
//                request.getEmail(),
//                request.getOtp(),
//                request.getNewPassword()
//        );
//        return "Password reset successful";
//    }
//}

package com.traveloop.controller;

import com.traveloop.dto.LoginRequest;
import com.traveloop.dto.SignupRequest;
import com.traveloop.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // signup
    @PostMapping("/signup")
    public Object signup(@RequestBody SignupRequest request) {
        return authService.signup(request);
    }

    // login (password)
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    // OTP request
    @PostMapping("/request-otp")
    public String requestOtp(@RequestParam String email) {
        return authService.requestOtp(email);
    }

    // OTP verify + JWT
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email,
                            @RequestParam String otp) {
        return authService.verifyOtpAndLogin(email, otp);
    }
}