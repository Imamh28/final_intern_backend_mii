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
import java.util.HashSet;
import java.util.Optional;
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
        checkCooldown(request.getEmail());

        Optional<Employee> existingEmployee = employeeRepo.findByEmail(request.getEmail());

        if (existingEmployee.isPresent()) {
            User existingUser = existingEmployee.get().getUser();

            if (!existingUser.getRoles().isEmpty()) {
                throw new RuntimeException("Email sudah terdaftar dan aktif. Silakan login.");
            }

            existingUser.setUsername(request.getUsername());
            existingUser.setPassword(passwordEncoder.encode(request.getPassword()));
            
            Employee emp = existingUser.getEmployee();
            emp.setName(request.getName());
            emp.setPhone(request.getPhone());
            
            userRepo.save(existingUser);
        } else {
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
        }

        String otp = generateAndSaveOtp(request.getEmail());
        sendEmail(request.getEmail(), otp);

        return "Registrasi berhasil. Silakan cek email Anda.";
    }

    @Transactional
    public String verifyOtp(VerifyOtpRequest request) {
        VerificationCode vc = verificationCodeRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Email tidak ditemukan atau belum terdaftar"));

        if (!vc.getCode().equals(request.getOtp())) {
            throw new RuntimeException("Kode OTP salah");
        }
        
        if (vc.isExpired()) {
            throw new RuntimeException("Kode OTP sudah kadaluarsa. Silakan daftar ulang.");
        }

        Employee employee = employeeRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Data karyawan tidak ditemukan"));

        User user = employee.getUser();

        if (!user.getRoles().isEmpty()) {
            return "Akun Anda sudah aktif sebelumnya.";
        }

        Role userRole = roleRepo.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Role USER belum tersedia"));

        user.getRoles().add(userRole);
        userRepo.save(user);
        
        verificationCodeRepo.delete(vc);

        return "Verifikasi Berhasil! Akun Anda kini aktif.";
    }

    private void checkCooldown(String email) {
        Optional<VerificationCode> activeOtp = verificationCodeRepo.findByEmail(email);
        if (activeOtp.isPresent()) {
            if (activeOtp.get().getExpiryDate().isAfter(LocalDateTime.now())) {
                throw new RuntimeException("Kode OTP sebelumnya masih aktif. Mohon tunggu 5 menit atau cek inbox/spam email Anda.");
            }
        }
    }

    private String generateAndSaveOtp(String email) {
        String otp = String.format("%06d", new Random().nextInt(999999));
        VerificationCode vc = verificationCodeRepo.findByEmail(email)
                .orElse(new VerificationCode());

        vc.setEmail(email);
        vc.setCode(otp);
        vc.setExpiryDate(LocalDateTime.now().plusMinutes(5)); 

        verificationCodeRepo.save(vc);
        return otp;
    }

    private void sendEmail(String to, String otp) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Kode Verifikasi Pendaftaran");
            message.setText("Kode OTP: " + otp + "\nBerlaku 5 menit.");
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace(); 
        }
    }
}