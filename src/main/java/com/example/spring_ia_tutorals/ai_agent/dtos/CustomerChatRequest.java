package com.example.spring_ia_tutorals.ai_agent.dtos;

import jakarta.validation.constraints.NotBlank;

public record CustomerChatRequest (
        @NotBlank String customerId,
        @NotBlank String message,
        String conversationId
){}
