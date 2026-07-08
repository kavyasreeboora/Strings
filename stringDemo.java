package com.Strings;

public class stringDemo {

	public static void main(String[] args) {

//		StringBuffer sb1=new StringBuffer();
//		System.out.println(sb1.length());
//		System.out.println(sb1.capacity());
//		
//		
//		StringBuffer sb2=new StringBuffer("kavya");
//		System.out.println(sb2.length());
//		System.out.println(sb2.capacity());
//		
//		StringBuffer sb3=new StringBuffer();
//        sb3.append("kavya");
//        System.out.println(sb3.length());
//        System.out.println(sb3.capacity());
//        
        
        System.out.println("**************************");
        
        StringBuffer sb4=new StringBuffer();
        sb4.append("kavyakavyakavyakAVYA");
        sb4.append("kavyakavyakavya");
        System.out.println(sb4.length());
        System.out.println(sb4.capacity());
        sb4.delete(5, 20);
        System.out.println(sb4.length());
        System.out.println(sb4.capacity());
        sb4.deleteCharAt(15);
        System.out.println(sb4.length());
        System.out.println(sb4.capacity());
	}

}
