package Stringmethods;

public class revome11 {


	    public static void main(String[] args) {
	        String input = "Hello#$123%^ World!";
	        
	        // 1. Extract and print only the special characters
	        // [a-zA-Z0-9\\s] matches all letters, digits, and spaces.
	        // The ^ inside [^...] means "NOT". 
	        // So this matches anything that is NOT a letter, number, or space.
	        String specialChars = input.replaceAll("[a-zA-Z0-9\\s]", "");
	        System.out.println("Special Characters Found: " + specialChars);
	        
	        // 2. Remove the special characters from the original string
	        // This replaces all special characters with nothing.
	        String cleanString = input.replaceAll("[^a-zA-Z0-9\\s]", "");
	        System.out.println("Cleaned String: " + cleanString);
	    }
	}


