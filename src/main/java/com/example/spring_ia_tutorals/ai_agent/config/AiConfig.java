package com.example.spring_ia_tutorals.ai_agent.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {
    @Bean
    public ChatClient getChatClient(ChatClient.Builder builder) {
        return builder.build();
    }
}
