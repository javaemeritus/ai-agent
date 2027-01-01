package com.example.spring_ia_tutorals.ai_agent.service;

import com.example.spring_ia_tutorals.ai_agent.dtos.AiSupportResponse;
import com.example.spring_ia_tutorals.ai_agent.dtos.CustomerChatRequest;
import com.example.spring_ia_tutorals.ai_agent.dtos.CustomerChatResponse;
import com.example.spring_ia_tutorals.ai_agent.dtos.TokenUsage;
import com.example.spring_ia_tutorals.ai_agent.tools.CustomerSupportTools;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.session.advisor.SessionAdvisors;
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
                                3. Invoke available Java tools when business data
                                   is required.
                                4. Never invent customer or order information.
                                5. Generate clear and professional responses.
                
                                Categories:
                                ORDER_STATUS, BILLING, REFUND, ACCOUNT,
                                DELIVERY, GENERAL, OTHER.
                
                                Sentiments:
                                POSITIVE, NEUTRAL, NEGATIVE.
                
                                If information is missing, ask the customer
                                for clarification.
                
                                Only report business actions that have actually
                                been confirmed by the relevant business service.
                                
            """;
        String conversionId = customerChatRequest.customerId();

        try {

            var resp = chatClient.prompt()
                    .system(systemPrompt)
                    .user("""
                                Customer ID: %s

                                Customer Message:
                                %s
                                """.formatted(
                            customerChatRequest.customerId(),
                            customerChatRequest.message()
                    ))
                    .advisors(SessionAdvisors.session(conversionId))
                    .tools(supportTools)
                    .call()
                    .responseEntity(AiSupportResponse.class);

            AiSupportResponse aiSupportResponse = resp.entity();

            ChatResponse chatResponse = resp.response();

            var usage = chatResponse.getMetadata().getUsage();

            var promptTokens = usage.getPromptTokens();
            var completionTokens = usage.getCompletionTokens();
            var totalTokens = usage.getTotalTokens();

            long latency = System.currentTimeMillis() - start;

            recordMetrics(
                    latency,
                    promptTokens,
                    completionTokens,
                    totalTokens,
                    "success"
            );

            return new CustomerChatResponse(
                    UUID.randomUUID().toString(),
                     aiSupportResponse,
                    new TokenUsage(promptTokens, completionTokens, totalTokens),
                    latency,
                    false,
                    conversionId
            );

        } catch (Exception exception) {
            long latency =
                    System.currentTimeMillis() - start;

            recordMetrics(
                    latency,
                    null,
                    null,
                    null,
                    "failure"
            );

            return new CustomerChatResponse(
                    UUID.randomUUID().toString(),
                    new AiSupportResponse("", "", "Our support assistant is temporarily unavailable. Please try again.", ""),
                    null,
                    latency,
                    true, conversionId
            );
        }
    }

    private void recordMetrics(
            long latency,
            Integer promptTokens,
            Integer completionTokens,
            Integer totalTokens,
            String status
    ) {
        meterRegistry.counter(
                "support.ai.requests",
                "status", status
        ).increment();

        meterRegistry.timer(
                "support.ai.latency"
        ).record(latency,
                java.util.concurrent.TimeUnit.MILLISECONDS);

        if (promptTokens != null) {
            meterRegistry.counter(
                    "support.ai.tokens",
                    "type", "prompt"
            ).increment(promptTokens);
        }

        if (completionTokens != null) {
            meterRegistry.counter(
                    "support.ai.tokens",
                    "type", "completionTokens"
            ).increment(completionTokens);
        }

        if (totalTokens != null) {
            meterRegistry.counter(
                    "support.ai.tokens",
                    "type", "totalTokens"
            ).increment(totalTokens);
        }

    }
}
