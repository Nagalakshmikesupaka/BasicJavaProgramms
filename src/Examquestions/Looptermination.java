package Examquestions;

public class Looptermination {
	    public static void main(String[] args) {
	        for (int i = 1; i <= 10; i++) {
	            if (i == 9)
	            {
	                System.out.println("Loop terminated at i = " + i);
	                break; // exits the loop when i == 5
	            }
	            System.out.println("i = " + i);
	        }
	        System.out.println("Program continues after the loop.");
	    }
	}


