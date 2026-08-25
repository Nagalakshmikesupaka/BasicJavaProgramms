package Datatypes;

public class Swapnumbers {

	public static void main(String[] args) {
		int a= 12;
		int b= 20;
		// Swapping Logic using Arithmetic
        a = a + b; // a becomes 32 (12 + 20)
        b = a - b; // b becomes 12 (32 - 20). b is now successfully swapped!
        a = a - b; // a becomes 20 (32 - 12). a is now successfully swapped!

        System.out.println("--- After Swap (Math Trick) ---");
        System.out.println("a = " + a + ", b = " + b);
    }
}
		

	
