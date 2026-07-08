package com.Strings;

import java.util.Scanner;

public class palindromeStrings {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String");
		String st=sc.nextLine();
		
		
		
			String rev="";
		
		for(int i=st.length()-1;i>=0;i--) {
			rev=rev+st.charAt(i);
		}
		
		if(st.equals(rev)) {
			System.out.println("palindrome");
		}else {
			System.out.println("not a palindrome");
		}
		
		
		
		
		
		
	}

}
