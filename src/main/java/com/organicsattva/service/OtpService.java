package com.organicsattva.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class OtpService {
    @Autowired
    private JavaMailSender emailSender;

    public String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }  

    public void sendOtpEmail(String email, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("OTP For Forgot Password ");
        message.setText("Your OTP Code For Rest Password  is: " + otp 
        		+ " \r\n"+ " \r\n"+ " \r\n"
+"This email is in response to a request to recover a forgotten password. You can ignore this email if you did not submit this request.\r\n"
+ "Use this passcode to reset your password.\r\n"
+ "Passcode expires in 10 minutes.\r\n"
+ "Do not reply to this email.");
        emailSender.send(message);
    }
}
