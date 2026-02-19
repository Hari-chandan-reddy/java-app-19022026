package com.codegnan.javaapp19022026.entity;

import java.util.Comparator;

public class IdComparator implements Comparator{
	@Override
	public int compare(Object o1, Object o2) {
		int currentId = 0, otherId = 0;
		if(o1 instanceof Product) {
			Product currentProduct = (Product) o1;
			Product otherProduct = (Product) o2;
			
			currentId = currentProduct.getId();
			otherId = otherProduct.getId();
		} else if(o1 instanceof Customer) {
			Customer currentCustomer = (Customer) o1;
			Customer otherCustomer = (Customer) o2;
			
			currentId = currentCustomer.getId();
			otherId = otherCustomer.getId();
		} else if(o1 instanceof Order) {
			Order currentOrder = (Order) o1;
			Order otherOrder = (Order) o2;
			
			currentId = currentOrder.getId();
			otherId = otherOrder.getId();
		}
		
		if(currentId > otherId) {
			return 1;
		} else if(currentId < otherId) {
			return -1;
		}
		
		
		return 0;
	}
}
