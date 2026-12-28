package com.example.spring_ia_tutorals.ai_agent.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public String getOrderStatus(String orderId) {
        if ("ORD-1001".equals(orderId)) {
            return "Your order is currently in transit.";
        }

        return "Order not found.";
    }
}
