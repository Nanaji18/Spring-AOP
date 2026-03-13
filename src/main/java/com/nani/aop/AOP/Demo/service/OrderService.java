package com.nani.aop.AOP.Demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nani.aop.AOP.Demo.model.Order;
import com.nani.aop.AOP.Demo.repo.OrderRepository;

@Service
public class OrderService {
	
	 @Autowired
	    private OrderRepository orderRepository;

	    public void placeOrder(Order order) {

	        if(order.getTotalPrice() <= 0){
	            throw new RuntimeException("Invalid order amount");
	        }

	        orderRepository.save(order);

	        System.out.println("Order placed successfully");
	    }

}
