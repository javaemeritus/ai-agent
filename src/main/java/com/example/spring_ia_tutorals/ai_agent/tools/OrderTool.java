package com.example.spring_ia_tutorals.ai_agent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OrderTool {
    private final Map<String, String> orders = Map.of(
            "ORD-001", "SHIPPED",
            "ORD-002", "DELIVERED",
            "ORD-003", "PROCESSING"
    );

    @Tool(description = "Get an order status by providing its order id, e.g ORD-001")
    public String getOrderStatus(@ToolParam(description = "Order id like ORD-001") String orderId) {
        System.out.println("Fetchng order status for order id " + orderId);

        return orders.getOrDefault(orderId, "NOT_FOUND");
    }
}
