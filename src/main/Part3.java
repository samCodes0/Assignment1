package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

public class Part3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the number of students you wish to enter grades for:");
		int numStudents = sc.nextInt();
		HashMap<Integer, String> studentIDAndName = new HashMap();  // maps student id's to student names
		HashMap<Integer, Double> studentIDAndGrade = new HashMap();  // maps student id's to student grades
		int[] studentIDs = new int[numStudents];
		for (int i = 0; i < numStudents; i++) {
			System.out.println("Enter details for student " + (i + 1));
			System.out.print("Name: ");
			String studentName = sc.nextLine();
			sc.nextLine();
			System.out.print("\nID: ");
			int studentID = sc.nextInt();
			System.out.print("\nGrade: ");
			double studentGrade = sc.nextDouble();
			
			studentIDAndName.put(studentID, studentName);
			studentIDAndGrade.put(studentID, studentGrade);
			studentIDs[i] = studentID;
		}
		ArrayList<Integer> studentIDSortedByGrade = new ArrayList<Integer>();
		studentIDSortedByGrade.add(studentIDs[0]);
		for (int i = 1; i < studentIDs.length; i++) {
			for (int j = i - 1; j >= 0; j--) {
				if (studentIDAndGrade.get(studentIDs[i]) > studentIDAndGrade.get(studentIDSortedByGrade.get(j))) {
					studentIDSortedByGrade.add(j + 1, studentIDs[i]);
					break;
				} else if (j == 0) {
					// we have reached the first element in the sorted list,
					// and we have not found a studentID from the sorted list that has a grade less than the studentID from the
					// unsorted list. So this studentID should go at the beginning
					studentIDSortedByGrade.add(0, studentIDs[i]);
				}
			}
		}
		System.out.println(studentIDSortedByGrade);
		sc.close();
	}
	
	private static ArrayList<Integer> sortStudentIDByGrade(HashMap<Integer, Double> studentIDAndGrade, int numStudents) {
		ArrayList<Integer> studentIDs = new ArrayList<Integer>();
		// TODO: fill studentIDs with the keys from studentIDAndGrade
		return null;
	}
}
