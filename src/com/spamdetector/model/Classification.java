package com.spamdetector.model;
import weka.classifiers.bayes.NaiveBayes;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
public class Classification {
	 private static weka.classifiers.Classifier classifier;
	private static Instances dataStructure;
	public Classification(String datasetpath)throws Exception{
		DataSource Source= new DataSource(datasetpath);
		dataStructure=Source.getDataSet();
		if(dataStructure.classIndex()==-1)
			dataStructure.setClassIndex(dataStructure.numAttributes()-1);
			classifier = new NaiveBayes();
			 classifier.buildClassifier(dataStructure);
	}
	
	 public static double[]  distributionForInstance(Instance instance) throws Exception {
	        instance.setDataset(dataStructure);
	        return classifier.distributionForInstance(instance);
	    }
	 public static Instance extractfeatures(String emailText) {
		    Instance instance = new DenseInstance(dataStructure.numAttributes());
		    instance.setDataset(dataStructure);
		    for(int i = 0; i < dataStructure.numAttributes() - 1; i++) { 
		        String attrName = dataStructure.attribute(i).name();
		        
		        double value = 0.0;
		        if (attrName.startsWith("word_freq_")) {
		            String word = attrName.substring("word_freq_".length());
		            value = countWord(emailText, word);
		        } else if (attrName.startsWith("char_freq_")) {
		            char ch = getCharForAttribute(attrName); // implement this
		            value = countCharFrequency(emailText, ch);
		        } else if (attrName.startsWith("capital_run_length_")) {
		            value = computeCapitalRunLength(emailText, attrName);
		        }

		        instance.setValue(dataStructure.attribute(i), value);
		    }
		    return instance;
		}
	 private static char getCharForAttribute(String attrName) {
		    switch(attrName) {
		        case "char_freq_semicolon": return ';';
		        case "char_freq_leftparen": return '(';
		        case "char_freq_leftbracket": return '[';
		        case "char_freq_exclam": return '!';
		        case "char_freq_dollar": return '$';
		        case "char_freq_hash": return '#';
		        default: return '\0'; 
		    }
		}

	 private static double countCharFrequency(String text, char ch) {
		    if (ch == '\0') return 0.0;
		    int count = 0;
		    int length = text.length();
		    for (int i = 0; i < length; i++) {
		        if (text.charAt(i) == ch) {
		            count++;
		        }
		    }
		    return length > 0 ? (double) count / length : 0.0;
		}

	 private static double computeCapitalRunLength(String text, String attrName) {
		    int maxRun = 0, runSum = 0, runCount = 0;
		    int currentRun = 0;

		    for (int i = 0; i < text.length(); i++) {
		        char ch = text.charAt(i);
		        if (Character.isUpperCase(ch)) {
		            currentRun++;
		        } else {
		            if (currentRun > 0) {
		                maxRun = Math.max(maxRun, currentRun);
		                runSum += currentRun;
		                runCount++;
		                currentRun = 0;
		            }
		        }
		    }
		    if (currentRun > 0) {
		        maxRun = Math.max(maxRun, currentRun);
		        runSum += currentRun;
		        runCount++;
		    }

		    if (attrName.equals("capital_run_length_average")) {
		        return runCount > 0 ? (double) runSum / runCount : 0.0;
		    } else if (attrName.equals("capital_run_length_longest")) {
		        return maxRun;
		    } else if (attrName.equals("capital_run_length_total")) {
		        return runSum;
		    }
		    return 0.0; 
		}


	public static double countWord(String text, String word) {
		String[] token=text.toLowerCase().split("\\W+");
		int c=0;
		for(String t:token) {
			if(t.equals(word)) c++;
		}
		return (double) c;
	}
	public static boolean classifyEmail(String emailText) throws Exception{
		Instance instance= extractfeatures(emailText);
		for (int i = 0; i < instance.numAttributes() - 1; i++) {
			  System.out.println(instance.attribute(i).name() + ": " + instance.value(i));
	    }
		
		double result=classifier.classifyInstance(instance);

		String label = dataStructure.classAttribute().value((int) result);
		return label.equalsIgnoreCase("1");
	}
	public static Instances getDataStructure() {
	    return dataStructure;
	}

}
	
