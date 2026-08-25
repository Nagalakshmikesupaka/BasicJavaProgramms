package Variables;

public class Localvariables {
 
		void CSE()
		{
			System.out.println("Computer science and enginering");
		    int D = 526;         //Local variables 1
			System.out.println(D);
			 	
		}
	    void Mech() 
	    {
	    	System.out.println("Mechanical");
	    	int A =26; //Local variables 2
	    	System.out.println(A);
	    	
	    }
		public static void main(String[] args)
		{
			  String A =("Local variable example"); //Local variables 3
			  System.out.println(A);
			  Localvariables referenceobj = new Localvariables();
			  referenceobj.CSE(); // calling the method with object reference
			  referenceobj.Mech(); 
			  
			  
			 
			  
			  
		}
}