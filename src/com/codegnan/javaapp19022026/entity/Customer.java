package com.codegnan.javaapp19022026.entity;

public class Customer {
//public class Customer implements Comparable{
	private int id;
	private String firstName;
	private String lastName;
	
	public Customer() {
		
	}

	public Customer(int id, String firstName, String lastName) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public int getId() {
		return id;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	/*
	@Override
	public int compareTo(Object o) {
		Customer currentObject = this;
		Customer otherObject = (Customer) o;
		
		if(currentObject.id > otherObject.id) {
			return 1;
		} else if(currentObject.id < otherObject.id) {
			return -1;
		}
				
				
		return 0;
	}
	*/
}
