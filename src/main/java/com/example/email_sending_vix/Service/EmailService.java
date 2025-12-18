package com.example.email_sending_vix.Service;

import com.example.email_sending_vix.EmailDetails;

public interface EmailService {
    String sendEmail(EmailDetails emailDetails);
    String multipleSendEmail(EmailDetails emailDetails);
}
