package com.example.spring_ia_tutorals.ai_agent.service;

import com.example.spring_ia_tutorals.ai_agent.dtos.CustomerChatRequest;
import com.example.spring_ia_tutorals.ai_agent.dtos.CustomerChatResponse;
import com.example.spring_ia_tutorals.ai_agent.tools.CustomerSupportTools;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CustomerSupportService {
    private final ChatClient chatClient;

    private final CustomerSupportTools supportTools;

    private final MeterRegistry meterRegistry;

    public CustomerSupportService(ChatClient chatClient, CustomerSupportTools supportTools, MeterRegistry meterRegistry) {
        this.chatClient = chatClient;
        this.supportTools = supportTools;
        this.meterRegistry = meterRegistry;
    }

    public CustomerChatResponse handle(CustomerChatRequest  customerChatRequest) {
        long start = System.currentTimeMillis();

        String systemPrompt = """
            You are an intelligent customer support assistant.

            Your responsibilities:

            1. Classify customer requests.
            2. Identify customer sentiment.
            3. Use available tools when business data is required.
            4. Never invent customer or order information.
            5. Generate clear and professional responses.

            Supported categories:
            ORDER_STATUS, BILLING, REFUND, ACCOUNT,
            DELIVERY, GENERAL, OTHER.

            Return your response in JSON format:

            {
                "category": "ORDER_STATUS",
                "sentiment": "NEUTRAL",
                "answer": "Your order is in transit.",
                "nextAction": "NONE"
            }
            """;

        try {
            String response = chatClient.prompt()
                    .system(systemPrompt)
                    .user(customerChatRequest.message())
                    .tools(supportTools)
                    .call()
                    .content();

            long latency = System.currentTimeMillis() - start;

            meterRegistry.counter(
                    "support.ai.requests",
                    "status", "success"
            ).increment();

            meterRegistry.timer(
                    "support.ai.latency"
            ).record(latency,
                    java.util.concurrent.TimeUnit.MILLISECONDS);

            return new CustomerChatResponse(
                    UUID.randomUUID().toString(),
                    "CLASSIFIED_BY_MODEL",
                    "MODEL_DETERMINED",
                     response,
                    "NONE",
                    null,
                    latency
            );

        } catch (Exception exception) {
            long latency =
                    System.currentTimeMillis() - start;

            meterRegistry.counter(
                    "support.ai.requests",
                    "status", "failure"
            ).increment();

            return new CustomerChatResponse(
                    UUID.randomUUID().toString(),
                    "OTHER",
                    "NEUTRAL",
                    "Our support assistant is temporarily unavailable. Please try again.",
                    "RETRY",
                    null,
                    latency
            );
        }
    }
}
