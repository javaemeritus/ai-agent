package com.example.spring_ia_tutorals.ai_agent.controller;

import com.example.spring_ia_tutorals.ai_agent.dtos.OrderRequest;
import com.example.spring_ia_tutorals.ai_agent.dtos.OrderResponse;
import org.springframework.ai.agent.Agent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderAgentController {

    private final Agent<String, OrderResponse> orderAgent;

    public OrderAgentController(Agent<String, OrderResponse> orderAgent) {
        this.orderAgent = orderAgent;
    }

    @PostMapping("/status")
    public OrderResponse getOrderStatus(@RequestBody OrderRequest orderRequest){
        return orderAgent.result(orderRequest.getMessage()).output();
    }
}
