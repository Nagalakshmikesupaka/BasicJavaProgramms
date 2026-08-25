package Variables;

public class Methodtype31 {

	void Addition(int e,int b)
	{
		System.out.println("The Addition of two numbers:"+(e+b));
	}
	
	void Substraction(int w,int d)
	{
		System.out.println("The Substraction of two nubers:"+(w-d));
	}
	void Multiplication(int v,int m)
	{
		System.out.println("The Multiplication of two numbers:"+(v*m));
	}

	public static void main(String[] args) {
		Methodtype31 m3 =new Methodtype31();
		m3.Addition(10,20);
		m3.Substraction(21,24);
		m3.Multiplication(31,2);

	}

}
