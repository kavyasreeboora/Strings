package com.Strings;

import java.util.Scanner;

public class VowelsConsonantsSpecialSymbols {

	public static void main(String[] args) {
    
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter a string:");
		String st=sc.nextLine().toLowerCase();
		
		int vowels=0;
		int consonants=0;
		int special=0;
		int digits=0;
		
		for(int i=0;i<st.length();i++) {
			char ch=st.charAt(i);
			if(ch>='a'&&ch<='z') {
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
					vowels++;
					
				}else {
					consonants++;
					
				}
			}else if(Character.isDigit(ch)) {
				digits++;
				
			}else {
				special++;
			}
			
		}
		System.out.println("vowels:"+vowels);
		System.out.println("consonants:"+consonants);
		System.out.println("special:"+special);
		System.out.println("digits:"+digits);
		
		
		
		
	}

}
