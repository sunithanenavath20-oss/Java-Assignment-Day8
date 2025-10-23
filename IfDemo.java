package com.codegnan.conditionalStmts;

import java.util.Scanner;



public class IfDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();
		//if syntax
		if(number>0) {
			System.out.println("The number" + number + " is positive");
		
		}else {
			System.out.println("The number" + number + " is negative");
			
			
		}
		System.out.println("this statement is always execute");

	}

}
