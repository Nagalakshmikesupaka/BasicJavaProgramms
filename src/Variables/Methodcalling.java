package Variables;

public class Methodcalling {
	static void method1()
	{
		System.out.println("Enter method1");
	
	}
	void method2()
	{
	    System.out.println("Enter method2");
	    Methodcalling.method3();// we can call it class name with method 
	}
    static void method3()
    {
    	System.out.println("Enter method3");
    
    }
    void method4()
    {
    	System.out.println("Enter method4");
    	method3();//directly calling method name
    }
	public static void main(String[] args) {
		System.out.println("hi im main method");
		method1();
		Methodcalling ref=new Methodcalling();
		ref.method2();
		ref.method4();
		
		

	}

}
