package com.example.email_sending_vix;

import java.util.List;
import lombok.Data;

@Data
public class EmailDetails {

    private List<String> recipients;
    private String subject;
    private String messageBody;
}
