//Britttany Romero, CIS406, Lab Submission: Travel Time Calculator
package travelTimeConverter;

import java.util.Scanner;

public class TravelTimeConverter {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Welcome to the Travel Time Calculator\n");
		
		System.out.print("Enter miles:           ");
		double miles = sc.nextDouble();
		
		System.out.print("Enteer miles per hour: ");
		double mph = sc.nextDouble();
		System.out.println();
		
		double totalHours = miles / mph;
		
		int hours = (int) totalHours;
		
		int minutes = (int) Math.round((totalHours - hours) * 60);
		
		System.out.println("Estimated travel time");
		System.out.println("---------------------");
		System.out.println("Hours:   " + hours);
		System.out.println("Minutes: " + minutes);
		System.out.println("\nBye!!");
		
		sc.close();

	}

}
