package com.nani.aop.AOP.Demo.model;

public class Order {
	
	private String orderId;
    private String product;
    private int quantity;
    private double price;

    public Order(String orderId, String product, int quantity, double price) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    public double getTotalPrice() {
        return quantity * price;
    }

}
