package Variables;

public class Staticmethod1 {
	
	
	public static void main(String[] args) {
//		    System.out.println(2 * 2);
//	        System.out.println(2 * 2 * 2);
//	        
//	        // Calculate for 3
//	        System.out.println(3 * 3);
//	        System.out.println(3 * 3 * 3); 
//	        
//	        // Calculate for 4
//	        System.out.println(4 * 4);
//	        System.out.println(4 * 4 * 4);
	
	        printSquareAndCube(2);
	        printSquareAndCube(3);
	        printSquareAndCube(4);
	    }

	    public static void printSquareAndCube(int x) {
	        System.out.println(x * x);
	        System.out.println(x * x * x);
	    }
	}

