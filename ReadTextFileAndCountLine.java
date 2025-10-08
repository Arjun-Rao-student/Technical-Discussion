package com.example.Qs;

import java.io.*;


//Write a program that reads a text file and counts lines, words, and characters.
public class ReadTextFileAndCountLine {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		String filePath = "C:\\Users\\ABCOM\\Desktop\\sample.txt.txt";
		int lineCount = 0, wordCount =0, charCount =0;
		try (BufferedReader reader = new BufferedReader (new FileReader(filePath))){
			String line;
			while ((line = reader.readLine()) != null) {
				lineCount++;
				charCount += line.length();
				String[] words = line.trim().split("\\s+");
				if (line.trim().length()>0) {
					wordCount += words.length;
				}
			}
			System.out.println("total Lines:" + lineCount);
			System.out.println("total Words:" + wordCount);
			System.out.println("Total Characters:"+charCount);
			
		

		}
		
		
		// What is the difference between == and equals() when comparing strings?
		
		

	}

}
