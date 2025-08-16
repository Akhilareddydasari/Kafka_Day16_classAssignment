package com.example.kafkacasestudy.controller;

import com.example.kafkacasestudy.service.OrderProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public String placeOrder(@RequestBody String order) {
        orderProducer.sendOrder(order);
        return "Order placed successfully!";
    }
}
