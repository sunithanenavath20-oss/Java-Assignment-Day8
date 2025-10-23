package com.codegnan.conditionalStmts;

import java.util.Scanner;
public class BodyMassCalculate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter weight ");
		int weight = sc.nextInt();
		System.out.println("enter height");
		double height = sc.nextDouble();
		double BMI = weight/(height*height);
		System.out.println("BMI : " +BMI);
		if(BMI < 18.5) {
			String category = "underweight";
			System.out.println("category : "+ category);
		}else {
			if(BMI > 18.5 && BMI >24.9) {
				String category = "Normal";
				System.out.println("category : "+ category);
				
			}else {
				if(BMI > 25.0 && BMI < 29.9) {
					String category = "Overweight";
					System.out.println("category : "+ category);
				}else {
					if(BMI > 30.0) {
						String category = "obese";
						System.out.println("category : "+ category);
					}
				}
			}
		}
		sc.close();

	}

}
