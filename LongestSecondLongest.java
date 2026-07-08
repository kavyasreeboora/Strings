package com.Strings;

import java.util.Scanner;

public class LongestSecondLongest {

	public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("Enter a Sentence:");
     String sentence=sc.nextLine();
   
     String[]words=sentence.split(" ");
     String Longest=" ";
     String SecondLongest=" ";
     
     for(String word :words) {
    	 if(word.length()>Longest.length()) {
    		 SecondLongest=Longest;
    		 Longest=word;
    	 }else if(word.length()>SecondLongest.length() && !word.equals(Longest)) {
				SecondLongest=word;
     }
	}
     System.out.println("Longest:"+Longest);
     System.out.println("length:"+Longest.length());
     System.out.println("SecongLongest:"+SecondLongest);
     System.out.println("length:"+SecondLongest.length());
	}
}
