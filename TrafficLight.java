package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class TrafficLight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter traffic light state(Green,yellow,red)");
		String light = sc.next();
		System.out.println("enter an hour in 24-hour format ");
		int hour = sc.nextInt();
		if(light.equalsIgnoreCase("green")) {
			System.out.println("Go");
		}else {
			if(light.equalsIgnoreCase("red")) {
				System.out.println("Stop");
			}else {
				if(light.equalsIgnoreCase("Yellow")) {
					if(hour > 6 && hour <18) {
						System.out.println("Slow");
					}else {
						System.out.println("Stop");
					}
					
				}
			}
		}
		sc.close();

	}

}
