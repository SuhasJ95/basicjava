package com.classmethods;

public class Communication {
   public static void main(String[] args) {
	Communication.call("swaroop","sulochana");
	Communication.call("darshan","rashmika");

}

   private static void call(String hero, String heroine) {
       	System.out.println("hero " + hero + " is continuosly talking on mobile with " + heroine);
   } 

}

