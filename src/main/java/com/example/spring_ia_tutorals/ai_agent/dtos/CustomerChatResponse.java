package com.example.spring_ia_tutorals.ai_agent.dtos;

public record CustomerChatResponse (
        String requestId,

        String category,

        String sentiment,

        String answer,

        String nextAction,

        Integer totalTokens,

        Long latencyMs
) {}
