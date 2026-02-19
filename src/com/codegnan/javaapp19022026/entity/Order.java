package com.codegnan.javaapp19022026.entity;

public class Order {
//public class Order implements Comparable {
	private int id;
	private String orderDate;
	private double amount;
	
	public Order() {
		
	}

	public Order(int id, String orderDate, double amount) {
		this.id = id;
		this.orderDate = orderDate;
		this.amount = amount;
	}

	

	public int getId() {
		return id;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public double getAmount() {
		return amount;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	/*
	@Override
	public int compareTo(Object o) {
		Order currentObject = this;
		Order otherObject = (Order) o;
		
		if(currentObject.id > otherObject.id) {
			return 1;
		} else if(currentObject.id < otherObject.id) {
			return -1;
		}
		return 0;
	}*/
}
