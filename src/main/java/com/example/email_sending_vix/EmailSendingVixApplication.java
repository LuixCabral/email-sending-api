package com.example.email_sending_vix;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.example.email_sending_vix.Configuration.AIConfiguration;

@SpringBootApplication
@EnableConfigurationProperties(AIConfiguration.class)
public class EmailSendingVixApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmailSendingVixApplication.class, args);
	}

}
