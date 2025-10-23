package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class PerfectSquare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :  ");
		int num = sc.nextInt();
		double sqrt = Math.sqrt(num);
		int x = (int)sqrt;
		if(x*x == num) {
			System.out.println( num +"is a perfect sqaure number");
		}else {
				System.out.println(num  + "not a perfect square");
			}
		
		sc.close();

	}

}
