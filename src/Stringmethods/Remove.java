package Stringmethods;

public class Remove {

	    public static void main(String[] args) {
	        // Sample input string containing letters, numbers, and symbols
	        String input = "Java123Is456Fun!@#";
	        
	        // Remove all lowercase (a-z) and uppercase (A-Z) letters
	        String result = input.replaceAll("[a-zA-Z]", "");
	        
	        // Print the original and the modified string
	        System.out.println("Original String: " + input);
	        System.out.println("Resulting String: " + result);
	    }
	}
