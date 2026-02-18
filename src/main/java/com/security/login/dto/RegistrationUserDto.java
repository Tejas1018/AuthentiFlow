package com.security.login.dto;


import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
@Getter
public class RegistrationUserDto {
    private String username;
    private String email;
    private String password;


}
