package Variables;

import java.lang.ref.Reference;

public class Instantvariables {
	
	int D = 526; //Instant variable 1
	short A =20; //Instant variable 2
	String R = ("Hii Good Morning"); //Instant variable 3
	byte W =-128; //Instant variable 4
	char N ='D'; //Instant variable 5
	void Mech()
	{
		System.out.println("Mechanical");	
		Cse();
		
	}
    static void Cse()
    {
    	System.out.println("Computer science and enginering");   	
    }
	public static void main(String[] args) 
	{
		  Instantvariables referenceobj = new Instantvariables();
		  referenceobj.Mech();
		  referenceobj.Cse();
		  System.out.println(referenceobj.D);//Accessing the reference variable with reference variable
		  System.out.println(referenceobj.A);
		  System.out.println(referenceobj.R);
		  System.out.println(referenceobj.W);
		  System.out.println(referenceobj.N);
		  
		   
			  

	}

}
