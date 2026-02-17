package com.classmethods;

public class Getfact {

	public static void main(String[] args) {
         Getfact.fact(5);
	}

	private static void fact(int i) {
	        int s=1;
	        for(int n=1;n<=i;n++) {
	        	s=s*n;
	        		
	}
	        System.out.println("factorial:"+s);	
	}

}
    