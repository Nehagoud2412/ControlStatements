package com.codegnan.controlstatements;

import java.util.Scanner;

public class BasicDemo {

	public static void main(String[] args) {
	 Scanner scanner = new Scanner(System.in);
	 System.out.println("Enter Number");
	 int number = scanner.nextInt();
	 //if syntax
	 if (number > 0) {
		 System.out.println("The Number" + number + " is positive");
	 }
	 else {
		 System.out.println("The Number" + number + " is negative");

	}
	 System.out.println("The statement always execute");
	}

}
