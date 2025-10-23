package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class SalaryCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        System.out.println("enter employee Status(junior/Midlevel/senior): ");
        String status = sc.next();
        System.out.println("Enter experience of employee: ");
        int exp = sc.nextInt();
        System.out.println("enter performance score of an employee: ");
        int score = sc.nextInt();
        int salary = 0;
        if(status.equalsIgnoreCase("junior") && exp <= 2) {
           salary = 30000;
           System.out.println("salary of junior is: "+salary);
        }else {
        	if(status.equalsIgnoreCase("midlevel") && exp >2 && exp < 5) {
        		salary = 50000;
        		System.out.println("salary of experienced person is : "+ salary);
        	}else {
        		salary = 70000;
        		System.out.println("salary of senior  is : "+ salary);
        		
        		}
        }
        if(score >= 8) {
        	 double Bonus = salary * 0.10;
        	 System.out.println("bonus is: "+Bonus);
        }
        
	}

}
