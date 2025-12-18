package com.example.email_sending_vix.Controller;

import com.example.email_sending_vix.EmailDetails;
import com.example.email_sending_vix.Service.EmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/api/send")
    public String sendEmail(@RequestBody EmailDetails details) {
        String response = emailService.sendEmail(details);
        return response;
    }

    @PostMapping("/api/multiple-send")
    public String multipleSendEmail(@RequestBody EmailDetails details) {
        String response = emailService.multipleSendEmail(details);
        return response;
    }
}
