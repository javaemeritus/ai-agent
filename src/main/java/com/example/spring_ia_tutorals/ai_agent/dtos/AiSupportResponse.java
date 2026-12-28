package com.example.spring_ia_tutorals.ai_agent.dtos;

public record AiSupportResponse(
        String category,
        String sentiment,
        String answer,
        String nextAction
) {
}
