package com.Strings;

import java.util.Scanner;

public class CapitaliseFirstLetter {

	public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("Enter a String:");
     String st=sc.nextLine();
     
     String[]cap= st.split(" ");
     String result=" ";
     for(String Capital:cap) {
    	 if(!Capital.isEmpty()) {
    		 result = result + Character.toUpperCase(Capital.charAt(0))
    	        + Capital.substring(1).toLowerCase() + " ";
    	 }
     }
     System.out.println(result.trim());
     
     }

}
