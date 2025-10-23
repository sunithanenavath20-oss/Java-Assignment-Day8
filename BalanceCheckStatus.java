package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class BalanceCheckStatus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a balance: ");
		double balance = sc.nextDouble();
		System.out.println("your current balance is: "+balance);
		if(balance >= 1000) {
			System.out.println("Good standing");
		}else {
			      if(balance >500 && balance <999) {
				   System.out.println("low balance");
		                }else {
					System.out.println("Account Overdrawn");
					}
					
		}	
		sc.close();
					


	}

}
