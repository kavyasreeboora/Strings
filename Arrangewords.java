package com.Strings;

import java.util.Scanner;

public class Arrangewords {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("enter a sentence:");
		String sentence=sc.nextLine();
		String[] words=sentence.split(" ");
	    String[] result = new String[words.length];	
	    
	    for(String word:words) {
	    	char lastChar=word.charAt(word.length()-1);
	    	int position=lastChar- '0';
	    	String actualWord=word.substring(0,word.length()-1);
	    	result[position-1]=actualWord;
	    	}
	    for (String word : result) {
            System.out.print(word + " ");
        }
	} 

}
