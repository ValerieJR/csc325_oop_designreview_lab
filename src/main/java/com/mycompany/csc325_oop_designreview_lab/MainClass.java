/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

 public static void main(String[] args) {
	 Scanner scan = new Scanner(System.in);
		// ToDo 5: Fix the error

		// ToDo 6: Fix the constructor of the Student class
                // Todo 7: Create two classes for Freshman and Senior
                // ToDo 8: The senior class should have a minimum of 85 credits  

		// ToDo 9: Add a toString method for the Student class
		// ToDo 10: Add a toString method for the Freshman class

		Student std1= new Student("James", 20);
                // ToDo 11: Add a toString method for the Senior class

		Freshman std2= new Freshman("James", 20, 12); // name, age, credits

	 	Senior std3 = new Senior("John", 30, 90);


		 //User is asked for GPA input for each student
		 System.out.println("Please enter the GPA for the student");
		 std1.setGpa(scan.nextDouble());
		 System.out.println("Please enter the GPA for the Freshman");
		 std2.setGpa(scan.nextDouble());
		 System.out.println("Please enter the GPA for the Senior");
		 std3.setGpa(scan.nextDouble());

		// ToDo 12: Set the gpa of the student using the scanner and user
		// 			input and then print the output.

	 	//Student information is printed
		System.out.println(std1 + "GPA: " + std1.getGpa()+ "\n");
		System.out.println(std2+ "GPA: " + std2.getGpa() + "\n");
	 	System.out.println(std3+ "GPA: " + std3.getGpa()+ "\n");

		// ToDo 13: add comments and explain your code

	}

}

