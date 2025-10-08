package com.example.Qs;
//Write a program to sort a list of integers.
import java.util.*;
public class SortingListOfInt {

	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList();
		Collections.addAll(numbers,4,5,3,6,2,7,8);
		System.out.println("Original list:"+numbers);
		Collections.sort(numbers);
		System.out.println("Ascending order:"+ numbers);
		
		
		

	}

}
