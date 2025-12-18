package com.example.email_sending_vix.Service;

import com.example.email_sending_vix.EmailDetails;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.beans.factory.annotation.Value;


@Service
public class EmailServiceImp implements EmailService {

    private final JavaMailSender javaMailSender;

    @Autowired
    public EmailServiceImp(JavaMailSender javaMailSender){
        this.javaMailSender = javaMailSender;
    }

    @Value("${spring.mail.username}")
    private String sender;

    @Override
    public String sendEmail(EmailDetails emailDetails) {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setFrom(sender);
            mailMessage.setTo(emailDetails.getRecipients().toArray(new String[0]));
            mailMessage.setSubject(emailDetails.getSubject());
            mailMessage.setText(emailDetails.getMessageBody());
            
            javaMailSender.send(mailMessage);
            return "Success";
        } catch (Exception e) {
            return "Fail on sending the e-mail: " + e.getMessage();
        }
    }
    @Override
    public String multipleSendEmail(EmailDetails emailDetails) {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setFrom(sender);
            mailMessage.setTo(emailDetails.getRecipients().toArray(new String[0]));
            mailMessage.setSubject(emailDetails.getSubject());
            mailMessage.setText(emailDetails.getMessageBody());
            
            javaMailSender.send(mailMessage);
            return "Success";
        } catch (Exception e) {
            return "Fail on sending the e-mail: " + e.getMessage();
        }
    }
}
