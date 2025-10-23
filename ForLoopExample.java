
package com.codegnan.conditionalStmts;

public class ForLoopExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i= 0 ;i<10; i++) {
			if(i%2==0) {      //even numbers skip
				continue;
			}
			System.out.println(i);
		}

	}

}
