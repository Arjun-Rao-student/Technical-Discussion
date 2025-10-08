package com.example.Qs;
import java.util.*;
//Write a program to count occurrences of each word in a string
public class OccurrenceOfWordsInString {

	public static void main(String[] args) {
		String text = "Java is is is a great Programming language";
		String[] words = text.split("\\s+");
		HashMap<String, Integer> wordCount = new HashMap ();
		for (String word: words) {
			word = word.toLowerCase();
			if (wordCount.containsKey(word)) {
				wordCount.put(word,wordCount.get(word) +1);
			}else {
				wordCount.put(word, 1);
			}
		}
		for (String word: wordCount.keySet()) {
			System.out.println(word+":"+wordCount.get(word));
		}
		
		

	}

}
