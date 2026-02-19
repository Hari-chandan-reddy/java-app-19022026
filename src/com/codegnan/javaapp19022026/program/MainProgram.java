package com.codegnan.javaapp19022026.program;

import java.util.TreeSet;

import com.codegnan.javaapp19022026.entity.Customer;
import com.codegnan.javaapp19022026.entity.Product;
import com.codegnan.javaapp19022026.entity.IdCompartor;
import com.codegnan.javaapp19022026.entity.Order;

public class MainProgram {

	public static void main(String[] args) {
		
		Product product1 = new Product(101, "maggi", 25);
		Product product2 = new Product(102, "noodles", 35);
		Product product3 = new Product(103, "roti", 30);
		Product product4 = new Product(104, "Apple juice", 60);
		Product product5 = new Product(105, "Orange juice", 50);
		
		TreeSet<Product> productSet = new TreeSet<Product>(new IdCompartor());
		productSet.add(product5);
		productSet.add(product3);
		productSet.add(product2);
		productSet.add(product4);
		productSet.add(product1);
		
		for(Product product: productSet) {
			System.out.println("Product ID: " + product.getId());
			System.out.println("Product Name: " + product.getProductName());
			System.out.println("Product Price Name: " + product.getPrice());
			System.out.println();
		}
		
		
		
		
		Customer customer1 = new Customer(201, "Hari", "Chandan");
		Customer customer2 = new Customer(202, "Virat", "kohli");
		Customer customer3 = new Customer(203, "Akshay", "chow");
		Customer customer4 = new Customer(204, "Anuj", "jhaa");
		Customer customer5 = new Customer(205, "Madhu", "kumar");
		
		TreeSet<Customer> customerSet = new TreeSet<Customer>(new IdCompartor());
		customerSet.add(customer5);
		customerSet.add(customer3);
		customerSet.add(customer2);
		customerSet.add(customer4);
		customerSet.add(customer1);
		
		for(Customer customer: customerSet) {
			System.out.println("Customer ID: " + customer.getId());
			System.out.println("Customer First Name: " + customer.getFirstName());
			System.out.println("Customer Last Name: " + customer.getLastName());
			System.out.println();
		}
		
		
		Order order1 = new Order(301, "03-08-2016", 250);
		Order order2 = new Order(302, "31-06-2016", 210);
		Order order3 = new Order(303, "03-08-2016", 280);
		Order order4 = new Order(304, "03-11-2016", 300);
		Order order5 = new Order(305, "03-05-2016", 190);
		
		TreeSet<Order> orderSet = new TreeSet<Order>(new IdCompartor());
		orderSet.add(order3);
		orderSet.add(order5);
		orderSet.add(order2);
		orderSet.add(order4);
		orderSet.add(order1);
		
		
		for(Order order: orderSet) {
			System.out.println("Order ID: " + order.getId());
			System.out.println("Ordered Date: " + order.getOrderDate());
			System.out.println("Order Amount: " + order.getAmount());
			System.out.println();
		}
	}

}
