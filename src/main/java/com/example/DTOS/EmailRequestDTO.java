package com.example.DTOS;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailRequestDTO {
    private String recipient;
    private String subject;
    private String message;
    private String template;
    private String prompt;
}
