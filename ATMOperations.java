package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class ATMOperations{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double balance=50000;
		int pin=1234;
		int enteredPin;
		System.out.println("Enter your pin");
		enteredPin=sc.nextInt();
		if(enteredPin !=pin) {
			System.out.println("Invalid pin");
		}
		int choice;
		do {
			System.out.println("-------------------------------------");
			System.out.println("---------------ATM Menu----------------");
			System.out.println("---------------1.Deposit-----------------");
			System.out.println("---------------2.Withdraw-----------------");
			System.out.println("---------------3.Check balance-----------------");
			System.out.println("---------------4.exit----------------");
			System.out.println("---------------------------------------------");
			System.out.println("Enter your choice");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter the deposit amount: ");
				double depositAmount=sc.nextDouble();
				if(depositAmount %100!=0) {
					System.out.println("please deposit multiple of hunderads"+"like[700,1000,2000]");
				}
				else {
					if(depositAmount<500) {
						System.out.println("please deposit more than 500 rs");
					}
					else {
						balance+=depositAmount;
						System.out.println("deposited :"+depositAmount+"amount succesfully . new balance :"+balance);
					}
					
				}
				break;
			case 2:
				System.out.println("Enter the withdraw amount: ");
				double withdrawAmount=sc.nextDouble();
				if(withdrawAmount %100!=0) {
					System.out.println("please withdraw multiple of hunderads"+"like[700,1000,2000]");
				}
				else {
					if(withdrawAmount<500) {
						System.out.println("please withdraw more than 500 rs");
					}
					else {
						balance-=withdrawAmount;
						System.out.println("withdraw :"+withdrawAmount+"amount succesfully . new balance :"+balance);
					}
					
				}
				break;
			case 3:
				System.out.println("your ac balance is: "+balance);
				break;
			case 4:
				System.out.println("Existing  Thankyou you for using ATM");
				break;
			default:
				System.out.println("Invalid choice");
			}
		}
		while(choice!=4);
		sc.close();
	}

}