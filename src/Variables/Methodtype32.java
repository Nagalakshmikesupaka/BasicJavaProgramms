package Variables;

public class Methodtype32 {

	void sum(int v,int m)
	{
	System.out.println("Addition:" +(v + m));
	System.out.println("Substraction:"+(v-m));
	System.out.println("Multiplication:" +(v * m));
	System.out.println("Division:" +(v / m));
	}

	public static void main(String[] args) {
		Methodtype32 m3 =new Methodtype32();
		System.out.println("----1st one------");
		m3.sum(1,2);
		System.out.println("----2st one------");
		m3.sum(4,5);
		System.out.println("----3st one------");
		m3.sum(8,9);
		
	}

}
