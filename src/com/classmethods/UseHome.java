package com.classmethods;

public class UseHome {
	 static int value = 3;
     int num = 45; //Global variable
     
     void run() {
     	System.out.println("non static run method");
     }
     static void execute() {
     	System.out.println("static execute method");
     }
	public static void main(String[] args) {
		
       int num = 3; // Local variable
       System.out.println(" Local value: n="+num);
       System.out.println("==================");
       System.out.println("Global static value: value="+UseHome.value);
       UseHome.execute();
       System.out.println("==================");
       
       //Object creation
       UseHome o = new UseHome();
       o.run();
       System.out.println("non static num="+o.num);
      
	}

}
