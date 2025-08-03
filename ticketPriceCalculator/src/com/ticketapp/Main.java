package com.ticketapp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Ticket ticket = new Ticket();
		ArrayList<Person> people = new ArrayList<>();
		
		int people_count = 0;
		
		while(true) {
			try {
				System.out.print("How many tickets you wants to calculate? ");
				people_count = Integer.parseInt(sc.nextLine());
				
				if(people_count <= 0) {
					System.out.println("Enter the number greater than 0.");
					continue;
				}
				break;
			}catch(NumberFormatException e){
				System.out.println("Please enter a valid number.");
			}
		}
		
		
		for (int i = 0; i < people_count; i++) {
			System.out.println("\nDetail of "+(i+1)+" person ");
			System.out.print("Enter the name: ");
			String name = sc.nextLine();
			
			int age = 0;
			
			while(true) {
				try {
					System.out.print("Enter the age: ");
					age = Integer.parseInt(sc.nextLine());
					break;
				} catch (NumberFormatException e) {
					// TODO: handle exception
					System.out.print("Enter valid age.");
					
				}
			}
			Person person = new Person(name, age);
			people.add(person);
		}
		
		for (Person person : people) {
			double ticket_price = ticket.calculatePrice(person);
			System.out.println("\nName: "+person.getName() +" Age: "+person.getAge() +" Ticket Price: "+ticket_price);
		}
		
		sc.close();
	}

}
