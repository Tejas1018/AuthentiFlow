package com.security.login.controller;


import com.security.login.dto.LoginUserDto;
import com.security.login.dto.RegistrationUserDto;
import com.security.login.dto.VerifyUserDto;
import com.security.login.models.User;
import com.security.login.response.LoginResponse;
import com.security.login.service.AuthenticationService;
import com.security.login.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody RegistrationUserDto input) {
        try {
            User authenticatedUser = authenticationService.signUp(input);
            return ResponseEntity.ok(authenticatedUser);
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginUserDto input) {
        User user = authenticationService.autheticate(input);
        String jwtToken = jwtService.generateToken(user);
        LoginResponse loginResponse = new LoginResponse(jwtToken,jwtService.getJwtExpiration());
        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyUser(@RequestBody VerifyUserDto input) {
        try{
            authenticationService.verifyUser(input);
            return ResponseEntity.ok("Verified Successfully");
        }
        catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/resend")
    public ResponseEntity<?> resendVerificationCode(@RequestParam String email) {
        try{
            authenticationService.resendVerificationEmail(email);
            return ResponseEntity.ok("Verification code sent successfully");
        }
        catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



}
