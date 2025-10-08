package com.example.Qs;
import java.util.*;

//Write a program to find duplicate elements in an array

public class FindingDuplicates {

	public static void main(String[] args) {
		int[] array = {1,2,2,3,3,4,5,6,7};
		HashSet<Integer> uniqueElements = new HashSet();
		HashSet<Integer> duplicates = new HashSet();
		for(int num: array) {
			if(!uniqueElements.add(num)) {
				duplicates.add(num);
			}
		}
		if (duplicates.isEmpty()) {
			System.out.println("No duplicate elemnts found");
		}else {
			System.out.println("Duplicate elements are:" +duplicates);
			
		}
		
 
	}

}
