package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class GeometricClassify {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter four integers :  ");
		int a= sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int d = sc.nextInt();
		if(a==b && b==c && c==d) {
			System.out.println("square");
			}
		 if(a == c && b == d && !(a==b)) {
			System.out.println("Rectangle");
			}
				
		sc.close();

	}

}
