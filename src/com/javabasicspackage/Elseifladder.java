package com.javabasicspackage;

public class Elseifladder {
 public static void main(String[] args) {
	 int a=3;
		int b=3;
		if(a>b) {
			System.out.println("a:"+a);
		}
		else if(b>a) {
			System.out.println("b:"+b);
		}
		else if(a==b){
			System.out.println("a is equal to b");
		} else {
			System.out.println("not equal");
		}
		
		int age=1;
		if(age >= 22 && age >= 32) {
			System.out.println("eligible for marrige");
		} else if(age < 22) {
			System.out.println("Have some patience come when you reach 22 ");
		} else {
			System.out.println("you have lot of patience");
		}
		
		int num= 22;
		if(num >=22 && num <=32) {
			System.out.println("in  the range");
		} else if(num <= 22) {
			System.out.println("before the range");
		} else if(num >= 32) {
			System.out.println("after the range");
		} 
		
 }
}
