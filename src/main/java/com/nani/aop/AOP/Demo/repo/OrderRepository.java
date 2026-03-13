package com.nani.aop.AOP.Demo.repo;

import org.springframework.stereotype.Repository;

import com.nani.aop.AOP.Demo.model.Order;


@Repository
public class OrderRepository {
	
	public void save(Order order) {
        System.out.println("Order saved in DB. Amount: " + order.getTotalPrice());
    }

}
