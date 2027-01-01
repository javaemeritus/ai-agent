package com.example.spring_ia_tutorals.ai_agent.dtos;

public record CustomerChatResponse (
        String requestId,

        AiSupportResponse response,

        TokenUsage tokenUsage,

        Long latencyMs,

        boolean fallback,

                String conversationId
) {
}

