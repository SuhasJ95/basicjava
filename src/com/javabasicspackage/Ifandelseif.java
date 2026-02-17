package com.javabasicspackage;

public class Ifandelseif {
	public static void main(String[] args) {
		int money = 120;
		if(money >= 100) {
			System.out.println("Watch movie have fun");
		}
		
		int age = 1;
		if(age >= 18 && age <= 62) {
			System.out.println("Eligible for driving license");
		} else {
				System.out.println("Not eligible for license");
			}
		
		int age1 = 22;
		if(age1 >= 22 && age1 <= 32) {
			System.out.println("in range");
		} else {
			System.out.println("not in range");
		}
		
		int a=3;
		int b=4;
		if(a>b) {
			System.out.println("a:"+a);
		}
		else if(b>a) {
			System.out.println("b:"+b);
		}
		else {
			System.out.println("not equal");
		}
	}
}

