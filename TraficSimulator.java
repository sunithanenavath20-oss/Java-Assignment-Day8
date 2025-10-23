package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class TraficSimulator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter light state(Green/Yellow/Red)");
		String lightstate = sc.next();
		System.out.println("Enter Hour(0-23)");
		int hour = sc.nextInt();
		boolean isDaytime = (hour >= 6 && hour <= 18);
		String action;
		if(lightstate.equalsIgnoreCase("green")) {
			action = "Go";
		}else {
			if(lightstate.equalsIgnoreCase("red")){
				action = "stop";
			}else {
				if(lightstate.equalsIgnoreCase("yellow")) {
				if(isDaytime) {
					action = "slow";
				}else {
					action="stop";
				}
			}
					
	   }
			  System.out.println(action);
			  sc.close();

	}
	

}
