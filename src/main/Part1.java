package main;

import java.util.Scanner;

/**
 * @author Sam Doyle
 * Date: 01/30/2026
 * Program Description: This is a program for converting between celcius and Fahrenheit 
 */
public class Part1 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);  // scanner object for getting user input
		String shouldContinue;  // used to store user prompt for whether or not the program should continue
		
		System.out.println("Welcome to temperature converter,");
		System.out.println("I will convert between celcius and Fahrenheit,");

		do {
			String units;  // the units that the user is converting from
			System.out.print("Please enter the unit for your input (c = celcius, f = Fahrenheit): ");
			units = sc.nextLine();
			while (!(units.toLowerCase().equals("c") || units.toLowerCase().equals("f"))) {
				System.out.println("Invalid input");
				System.out.print("Please enter the unit for your input (c = celcius, f = Fahrenheit): ");
				units = sc.nextLine();
			}

			System.out.print("Please enter the temperature value to convert: ");
			double tempValue = sc.nextDouble();  // the value the user wants to convert
			double tempConverted = (units.toLowerCase().equals("c")) ? tempValue*1.8 + 32 : (tempValue - 32)/1.8;  // the temperature converted, either to celcius or fahrenheit depending on units 
			if (units.toLowerCase().equals("f")) {
				System.out.println(tempValue + " " + units + " is " + tempConverted + " c");
				if (tempConverted < 10.0) {
					System.out.println("This is a cold temperature");
				} else if (tempConverted <= 25) {
					System.out.println("This is a moderate temperature");
				} else {
					System.out.println("This is a hot temperature");
				}
			}
			else {
				System.out.println(tempValue + " " + units + " is " + tempConverted + " f");
				if (tempConverted < 50.0) {
					System.out.println("This is a cold temperature");
				} else if (tempConverted <= 77) {
					System.out.println("This is a moderate temperature");
				} else {
					System.out.println("This is a hot temperature");
				}
			}
			// check if the user wants to continue
			System.out.println("Do you wish to continue? (y = yes, n = no): ");
			sc.nextLine();
			shouldContinue = sc.nextLine();
			while (!(shouldContinue.toLowerCase().equals("y") || shouldContinue.toLowerCase().equals("n"))) {
				System.out.println("Invalid input");
				System.out.print("Do you wish to continue? (y = yes, n = no): ");
				shouldContinue = sc.nextLine();
			}
		} while (shouldContinue.toLowerCase().equals("y"));
		
	}
}
