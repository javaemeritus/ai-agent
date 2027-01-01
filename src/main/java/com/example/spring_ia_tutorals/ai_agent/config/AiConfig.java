package com.example.spring_ia_tutorals.ai_agent.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    private final SessionService sessionService;

    public AiConfig(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @Bean
    public ChatClient getChatClient(ChatClient.Builder builder) {
        return builder
                .defaultAdvisors(SessionAdvisors.builder(sessionService).build())
        .build();
    }
}
