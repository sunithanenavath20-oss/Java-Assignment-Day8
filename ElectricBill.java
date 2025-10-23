package com.codegnan.conditionalStmts;
import java.util.Scanner;	

public class ElectricBill{

 public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean isSeniorCitizen=true;
		Scanner sc = new Scanner(System.in);
        System.out.println("enter a electric units: ");
        double units = sc.nextDouble();
        double bill = 0;
        if(units >= 0 && units <= 100) {
        	bill = units * 1.50;
        	 }else {
        	if(units >= 101 && units <= 200) {
        		bill = units *2.00;
        	    }else {
        		if(units >= 201 && units <= 300) {
        			bill = units *3.00;
        			
        		}else {
        			if(units>300) {
        				bill = units * 5.00;
        			}else {
        			if(units > 10000) {
        				bill = units * 0.10;
        				
        			}else {
        				System.out.println("invalid input");
        				return;
        			}
        		
        		}
        		     }
        		}		
        }
        if(isSeniorCitizen) {
        	double discount = bill *0.05;
        	bill = bill-discount;
        	System.out.println("senior citizen discount applies : "+discount);
        }
        System.out.println("Final current bill is: "+bill);
	}

}
