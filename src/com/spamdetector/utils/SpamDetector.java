package com.spamdetector.utils;
import java.util.*;
public class SpamDetector {
	private static final List<String> SPAM_KEYWORDS = Arrays.asList("win","free","prize","cash","lottery","urgent","offer","unogeeks");
	public static boolean isSpam(String text) {
		String cleanedText=TextPreprocessor.cleanText(text);
		for(String K:SPAM_KEYWORDS) {
			if(cleanedText.contains(K)) {
				return true;
			}
		}
		return false;
	}
}
