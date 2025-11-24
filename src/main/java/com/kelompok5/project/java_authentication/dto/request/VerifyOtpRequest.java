package com.kelompok5.project.java_authentication.dto.request;

import lombok.Data;

@Data
public class VerifyOtpRequest {
    private String email;
    private String otp;    
}
