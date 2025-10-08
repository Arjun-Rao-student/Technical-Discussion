package com.example.Qs;

public class FactorialCal {
	public static long factorical(int n) {
		if (n<0)
			return 0;
		long result  = 1;
		for(int i=1;i<=n;i++)
		{
			  result *= i;
		}
		
	
		return result;
	}
	

	public static void main(String[] args) {
		int n = 5;
		long result = factorical(n);
		System.out.println(result);

	}

}
