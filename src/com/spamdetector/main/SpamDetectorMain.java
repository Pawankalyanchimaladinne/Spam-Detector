package com.spamdetector.main;
import com.spamdetector.model.*;
import com.spamdetector.utils.*;

import weka.core.Instances;

import com.spamdetector.model.Classification;
import java.util.*;
public class SpamDetectorMain {
	
	public static void main(String[] args) {
		try {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter email subject: ");
        String subject = sc.nextLine();
        System.out.print("Enter email content: ");
        String content = sc.nextLine();
        Classification cs=new Classification("C://Users//HP//Downloads//spambase//spambase.arff");
        String emailText = subject + " " + content;
        var instance = Classification.extractfeatures(emailText);
        double[] distribution = Classification.distributionForInstance(instance); 
       
        boolean spamDetected = false;

        Instances dataStructure = Classification.getDataStructure();
        if (dataStructure.classAttribute().numValues() > 1) {
        	int spamIndex = dataStructure.classAttribute().indexOfValue("1");
            if (spamIndex >= 0) {
                spamDetected = distribution[spamIndex] > 0.5;
                System.out.println("The email is classified as: " + (spamDetected ? "SPAM" : "NOT SPAM"));
            } else {
                System.out.println("Spam label not found in class attribute!");
            }
            
        }
			sc.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
