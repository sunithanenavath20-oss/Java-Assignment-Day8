package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class PriceCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the total price for online Shopping :  ");
        double TotalAmount = sc.nextDouble();
        System.out.println("Are you a member(True/False: ");
        boolean isMember = sc.nextBoolean();
        boolean festivalSeason = true;
        double disc = 0;
        double festivalDisc = 0;
        
        if(TotalAmount >= 10000) {
        	 disc = TotalAmount*0.20;
        	System.out.println("discount for greater than 10000 : " + disc);
        }else {
        	if(TotalAmount >5000 ){
        		disc = TotalAmount*0.10;
        		System.out.println("discount for greater than 5000: " + disc);
        	
        		}else {
        			System.out.println("no Discount");
        			return;
        }
      }
        if(festivalSeason) {
        	 festivalDisc = TotalAmount*0.05;
        	System.out.println("it is a festival season!! "+festDisc);
        	TotalAmount -= festivalDisc;
        	System.out.println("total money after festival applied: " + TotalAmount);
             }else {
        	     if(isMember) {
        		TotalAmount -= 200;
        		System.out.println("final amount is: "+TotalAmount);
        	}
        
        }
        
     
	}

}
