package com.example.Qs;
//Write a program to check if a number is prime.



public class PrimeOrNot {
	
	public static boolean isPrime(int n)
	{
		if(n<=1) return false;
		
		for(int i=2;i<= Math.sqrt(n);i++)
			if (n % i ==0) {
				return false;
			}
		
		return true;
		
	}

	public static void main(String[] args) {
		int number = 99;
		System.out.println(isPrime(number));

	}

}
