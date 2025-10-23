package com.codegnan.conditionalStmts;

import java.util.Scanner;

public class TaxPercentage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter income : ");
		double income = sc.nextDouble();
		double Tax = 0;
		if(income <= 10000) {
			Tax =income * 0.0;
			double IncomeTax = (Tax/income*100);
			System.out.println("income tax is: "+IncomeTax);
			
		}else {
			if(income > 10100 && income < 50000) {
				Tax = income *0.10;
				double IncomeTax = (Tax/income*100);
				System.out.println("income tax is: "+IncomeTax);

			 }else {
				if(income > 50001 && income < 100000) {
					Tax = income *0.20;
					double IncomeTax = (Tax/income*100);
					System.out.println("income tax is: "+IncomeTax);

					}else {
					if(income > 100000) {
						Tax = income *0.30;
						double IncomeTax = (Tax/income*100);
						System.out.println("income tax is: "+IncomeTax);

					}
				}
			}
		}
        sc.close();
	}

}
