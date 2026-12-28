package com.example.spring_ia_tutorals.ai_agent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CustomerSupportTools {
    private final OrderTool orderTool;

    public CustomerSupportTools(OrderTool orderTool) {
        this.orderTool = orderTool;
    }

    @Tool(description = "Get an order status by providing its order id, e.g ORD-001")
    public String getOrderStatus(@ToolParam(description = "Order id like ORD-001") String orderId) {
        System.out.println("[CustomerSupportTools] Fetching order status for order id " + orderId);

        return orderTool.getOrderStatus(orderId);
    }
}
