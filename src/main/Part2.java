package main;

import java.util.Scanner;

/**
 * @author Sam Doyle
 * Date: 01/30/2026
 * Program Description: This program prompts the user for a number in the range 10 to 500 and outputs all of the prime
 * numbers less than or equal to the number
 */
public class Part2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to prime generator,");
		System.out.println("I will generate all the prime number less than or equal to a number,");
		System.out.print("Please enter a number in the range 10 to 500: ");
		short userInput = sc.nextShort();
		while (userInput < 10 || userInput > 500) {
			System.out.println("The number you entered is not in the correct range");
			System.out.print("Please enter a number in the range 10 to 500: ");
			userInput = sc.nextShort();
		}
		System.out.println("Here are the prime numbers less than or equal to your number:");
		for (short i = 1; i <= userInput; i++) {
			if (checkPrime(i)) {
				System.out.print(i + ", ");
			}
		}
	}
	
	/**
	 * @param num the number to check for primality
	 * @return true if num is prime, false if not prime
	 */
	private static boolean checkPrime(short num) {
		// reject non positive integers
		if (num < 1) return false;
		// for all integers where 1 < i < num/2 check if divisible
		for (int i = 2; i < num/2; i++) {
			if (num % i == 0) {
				// if there is an integer i which divides num, such that i != 1 and i != num, then num is not prime
				return false;
			}
		}
		return true;
	}

}
