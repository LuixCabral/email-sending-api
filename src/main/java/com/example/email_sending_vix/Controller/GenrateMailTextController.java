package com.example.email_sending_vix.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.email_sending_vix.Service.GenerateMailTextService;

import com.example.DTOS.EmailRequestDTO;

@RestController
public class GenrateMailTextController {

    private final GenerateMailTextService generateMailTextService;

    public GenrateMailTextController(GenerateMailTextService generateMailTextService) {
        this.generateMailTextService = generateMailTextService;
    }

        @PostMapping("/api/generate-mail-text")
        public String generateMailText(@RequestBody EmailRequestDTO emailRequestDTO) {
        return generateMailTextService.generateMailText(emailRequestDTO.getPrompt(), emailRequestDTO.getTemplate());
    }

}
