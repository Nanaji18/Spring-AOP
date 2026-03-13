package com.nani.aop.AOP.Demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nani.aop.AOP.Demo.model.Order;
import com.nani.aop.AOP.Demo.service.OrderService;

@RestController
public class OrderController {
	
	@Autowired
    private OrderService orderService;

    @GetMapping("/order")
    public String createOrder(){

        Order order = new Order("101","Laptop",2,50000);

        orderService.placeOrder(order);

        return "Order Completed";
    }

}
