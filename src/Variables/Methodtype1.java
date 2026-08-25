package Variables;

public class Methodtype1 {
	
	void calculate() // void is a returntype without any value and without parameter
	{
		
	int h=20;
	int g=45;
	System.out.println("the sum of h and g is:"+(h+g));
	}
	
	public static void main(String[] args) {
		Methodtype1 ref1=new Methodtype1();
		ref1.calculate();

	}

}
