package com.example.Qs;
//Write a program to reverse a string.


public class StringProblem {
	public static String reverse(String name)
	{
		
		
		return new StringBuilder(name).reverse().toString();
	}

	
	public static void main(String[] args) {
		String Name= "Harry";
		System.out.println(reverse(Name));

	}

}
