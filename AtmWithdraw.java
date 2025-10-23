package com.codegnan.conditionalStmts;

import java.util.Scanner;



public class AtmWithdraw {
	public static void main(String[] args) {
		double balance = 10000;
	    Scanner sc = new Scanner(System.in);
        System.out.println("enter withdraw amount ");
        double withdrawAmount = sc.nextDouble();
        if(withdrawAmount <= balance) {
        	balance -= withdrawAmount;
        	System.out.println("withdraw successfull.Remaining balance is "+balance);
        }else {
        	System.out.println("Insufficient Funds");
        	
        }
        
  
}
}
