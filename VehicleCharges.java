package com.codegnan.conditionalStmts;

import java.util.Scanner;


public class VehicleCharges {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter vehicle type(car,Bike,Truck): ");
		String vehicle = sc.next();
		System.out.println("Enter the time of arrival(24-hour format) : ");
		int ArrivalTime = sc.nextInt();
		System.out.println("Enter the time of departure(24-hour format): ");
		int DepartureTime = sc.nextInt();
	    double Charge = 0;
		int stay = ArrivalTime-DepartureTime;
		if(vehicle.equalsIgnoreCase("car")){
			Charge = 50*stay;
		}else {
			if(vehicle.equalsIgnoreCase("Bike")) {
				Charge = 30*stay;
			}else {
				if(vehicle.equalsIgnoreCase("Truck")) {
				 Charge = 100*stay;	
				}
			}
			
		}
		if(stay > 5) {
			 double disc = 0;
					 disc = Charge*0.20;
					 
		}
	 if(ArrivalTime > 6 && ArrivalTime < 8) {
		 double SubCharge = Charge * 0.50;
				
			}
	 double TotalFee = Charge  disc + SubCharge;
	 System.out.println("Total parking fee : "+TotalFee);
		}
				
				
		

	}

}
