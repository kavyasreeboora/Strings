package com.Strings;


public class substring {

	
	public static void main(String[]args) {
		
		
		String str="abcabcdbb";
		int max=0;
		String temp = "";
		for(int i=0;i<str.length();i++) {
			
			for(int j=i;j<str.length();j++) {
				char ch=str.charAt(j);
				if(temp.indexOf(ch)!=-1) {
					break;
				}else {
					temp=temp+ch;
				}
				max=Math.max(max, temp.length());
			System.out.println("temp:"+temp);
			System.out.println(max);

			}
			
		}
		System.out.println(temp+" "+max);
		
	}
}
