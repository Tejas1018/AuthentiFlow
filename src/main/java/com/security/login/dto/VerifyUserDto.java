package com.security.login.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class VerifyUserDto {
    private String username;
    private String verificationCode;
}
