package com.example.spring_ia_tutorals.ai_agent.dtos;

public record TokenUsage(
        Integer promptTokens,
        Integer completionTokens,
        Integer totalTokens
) {}
