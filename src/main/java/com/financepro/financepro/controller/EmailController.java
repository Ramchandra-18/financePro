package com.financepro.financepro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.service.EmailService;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/test")
    public String sendTestEmail() {

        emailService.sendEmail(
                "rajalasangi@gmail.com",
                "FinancePro Test Email",
                "Congratulations! Email Service is Working.");

        return "Email Sent Successfully";
    }
}