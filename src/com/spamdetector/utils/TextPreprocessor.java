package com.spamdetector.utils;
import java.util.*;
public class TextPreprocessor {
	private static final List<String> STOP_WORDS= Arrays.asList("the","of","and","is","to","for","in","a","an");
	public static String cleanText(String text) {
		text=text.toLowerCase();
		text=text.replaceAll("[^a-zA-Z ]", "");
		StringBuilder sb = new StringBuilder();
		
		for(String stopWord:text.split("//s+")) {
			if(!STOP_WORDS.contains(stopWord)&& stopWord.length()>1) {
				sb.append(stopWord).append(" ");
			}
		}
		return sb.toString().trim();
	}
	public static String[] tokenize(String text) {
        return cleanText(text).split("\\s+");
    }
}
