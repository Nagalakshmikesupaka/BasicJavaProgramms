package Datatypes;
import java.util.Scanner;

public class Sum {

	
	    public static void main(String[] args) {
	        // Create a Scanner object named 'input' to read from the keyboard
	        Scanner input = new Scanner(System.in);

	        // 1. Take the first decimal number
	        System.out.print("Enter the first number: ");
	        double num1 = input.nextDouble();

	        // 2. Take the second decimal number
	        System.out.print("Enter the second number: ");
	        double num2 = input.nextDouble();

	        // 3. Calculate the sum
	        double sum = num1 + num2;

	        // 4. Print the final result
	        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
	        
	        // Close the scanner resource (good practice)
	        input.close();
	    }
	}

