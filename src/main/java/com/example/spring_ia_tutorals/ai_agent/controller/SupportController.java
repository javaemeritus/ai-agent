package com.example.spring_ia_tutorals.ai_agent.controller;

import com.example.spring_ia_tutorals.ai_agent.dtos.CustomerChatRequest;
import com.example.spring_ia_tutorals.ai_agent.dtos.CustomerChatResponse;
import com.example.spring_ia_tutorals.ai_agent.service.CustomerSupportService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/support")
public class SupportController {
    private final CustomerSupportService supportService;

    public SupportController(
            CustomerSupportService supportService) {

        this.supportService = supportService;
    }

    @PostMapping("/chat")
    public CustomerChatResponse chat(
            @Valid @RequestBody CustomerChatRequest request) {

        return supportService.handle(request);
    }
}
