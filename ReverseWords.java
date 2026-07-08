package com.Strings;

import java.util.Scanner;

public class ReverseWords {

	public static void main(String[] args) {
 
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a sentence:");
		String sentence=sc.nextLine();
		String[] words=sentence.split(""); 
		String result="";
		for(String word:words) {
			String rev="";
			for(int i=word.length()-1;i>=0;i--) {
				rev=rev+word.charAt(i);
			}
			result=rev+result;
		}
		System.out.println("Result:"+result);
		
	}

}
