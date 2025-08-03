package com.ticketapp;

public class Ticket {
	private double basePrice = 100.00;
	
	public double calculatePrice(Person person) {
		int age = person.getAge();
		
		if(age<=12) {
			return basePrice * 0.5;
		}
		else if (age >= 60) {
			return basePrice * 0.7;
		}
		else {
			return basePrice;
		}
	}
}
