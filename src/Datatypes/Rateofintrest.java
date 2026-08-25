package Datatypes;

public class Rateofintrest {


	    public static void main(String[] args) {
	        // 1. Inputs (Variables)
	        int p = 5000;    // Principal amount
	        int r = 5;       // Rate of interest (5%)
	        int t = 3;       // Time (3 years)

	        // 2. Formula Calculation
	        int si = (p * r * t) / 100;

	        // 3. Printing the results
	        System.out.println("Principal: " + p);
	        System.out.println("Rate: " + r + "%");
	        System.out.println("Time: " + t + " years");
	        System.out.println("Simple Interest = " + si);
	    }
	}
