package Variables;

public class Methodtypes {
	
	int A =10;// Instance variable
	static String B ="Hai im a static method";//static variable
	
	void Apple() 
	{
		System.out.println("Hey Im a Apple");
		System.out.println("A value is :"+A);//non static variable to non static method.
		System.out.println("The string value is :"+B);// Static variable to non static method
		Ball(); //method calling static method directly to non static method
		
	}
	static void Ball()
	{
		System.out.println("Hey Im a ball");
		System.out.println("Call the static variable  into static method:"+B);// we canot call the non static method into static method
	
	}

	public static void main(String[] args) {
		Methodtypes objref =new Methodtypes();
		objref.Apple();
	    Ball();
		
		
		
		

	}

}
