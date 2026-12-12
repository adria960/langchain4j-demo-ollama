package com.jaca.controller;

import com.jaca.model.OrderEntity;
import com.jaca.service.JavaTechAIAgent;
import com.jaca.service.OrderService;
import com.jaca.service.OrderSupportAIAgent;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai-support")
public class AiSupportController {

    private JavaTechAIAgent agent;

    private OrderSupportAIAgent orderSupportAIAgent;

    private OrderService orderService;

    public AiSupportController(
            JavaTechAIAgent agent,
            OrderSupportAIAgent orderSupportAIAgent, OrderService orderService) {
        this.agent = agent;
        this.orderSupportAIAgent = orderSupportAIAgent;
        this.orderService = orderService;
    }

    @GetMapping
    public String chat(
            @RequestParam String message) {
        return agent.chat(message);
    }

    @GetMapping("/order/noai/{id}")
    public OrderEntity getOrderStatus(
            @PathVariable String id) {
        System.out.println("id: " + id);
        return orderService.getOrderStatus(id);
    }

    @GetMapping("/order")
    public String orderSupport(
            @RequestParam String message) {
        return orderSupportAIAgent.chat(message);
    }

    @GetMapping("/order/inquiry")
    public String orderInquiry(
            @RequestParam String customerName,
            @RequestParam String orderId,
            @RequestParam String question) {
        return orderSupportAIAgent.handleOrderInquiry(customerName, orderId, question);
    }

}
