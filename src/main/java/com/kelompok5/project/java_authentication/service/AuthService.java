package com.kelompok5.project.java_authentication.service;

import com.kelompok5.project.java_authentication.dto.request.RegistrationRequest;
import com.kelompok5.project.java_authentication.dto.request.VerifyOtpRequest;
import com.kelompok5.project.java_authentication.model.*;
import com.kelompok5.project.java_authentication.repository.*;
import lombok.AllArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;

@Service
@AllArgsConstructor
public class AuthService {

    private final EmployeeRepository employeeRepo;
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final VerificationCodeRepository verificationCodeRepo;
    private final PasswordEncoder passwordEncoder;
    private final JavaMailSender mailSender;

    @Transactional
    public String register(RegistrationRequest request) {

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(new HashSet<>());

        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());

        user.setEmployee(employee);  
        employee.setUser(user);    

        userRepo.save(user); 

        String otp = String.format("%06d", new Random().nextInt(999999));
        VerificationCode vc = verificationCodeRepo.findByEmail(request.getEmail())
                .orElse(new VerificationCode());
        vc.setEmail(request.getEmail());
        vc.setCode(otp);
        vc.setExpiryDate(LocalDateTime.now().plusMinutes(5));
        verificationCodeRepo.save(vc);

        sendEmail(request.getEmail(), otp);

        return "Registrasi berhasil.";
    }

    @Transactional
    public String verifyOtp(VerifyOtpRequest request) {
        VerificationCode vc = verificationCodeRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Email salah"));
                
        if (!vc.getCode().equals(request.getOtp()) || vc.isExpired()) {
            throw new RuntimeException("OTP Invalid");
        }

        Employee employee = employeeRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Employee tidak ditemukan"));

        User user = employee.getUser();
        
        Role userRole = roleRepo.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Role USER tidak ditemukan"));
                
        user.getRoles().add(userRole);
        
        userRepo.save(user); 
        
        verificationCodeRepo.delete(vc);

        return "Akun aktif.";
    }

    private void sendEmail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Kode Verifikasi Pendaftaran");
        message.setText("Kode OTP Anda adalah: " + otp + "\nKode ini berlaku selama 5 menit.");
        mailSender.send(message);
    }
}