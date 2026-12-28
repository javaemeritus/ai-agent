package com.example.spring_ia_tutorals.ai_agent.config;

import com.example.spring_ia_tutorals.ai_agent.dtos.OrderResponse;
import com.example.spring_ia_tutorals.ai_agent.tools.OrderTool;
import org.springframework.ai.agent.Agent;
import org.springframework.ai.agent.chatclient.ChatClientAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentConfig {

    @Bean
    Agent<String, OrderResponse> orderAgent(
            ChatClient.Builder chatClientBuilder,
            OrderTool orderTool
    ) {
        ChatClient chatClient = chatClientBuilder
                .defaultSystem("""
                        When the user provides an order ID,
                        use getOrderStatus to retrieve the order status
                        
                        Never invent order information.
                        
                        if an order does not exist , return NOT_FOUND as the status
                        
                        if the order id is missing, as the user to provide order id
                        
                        Provide a short customer friendly message
                        """)
                .defaultTools(orderTool)
                .build();

        return ChatClientAgent.of(chatClient, OrderResponse.class);
    }
}
