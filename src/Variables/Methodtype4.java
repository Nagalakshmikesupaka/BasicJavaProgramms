package Variables;

public class Methodtype4 {
	int Sum(int a, int b, int c) 
		{
			System.out.println("the sum of all values:"+(a+b+c));
			return c;
		}
	
		public static void main(String[] args) {
		Methodtype4 m4=new Methodtype4();
		System.out.println(m4.Sum(1, 2, 3));
		Methodtype4 V = new Methodtype4();
		System.out.println(V.Division(20, 5));
	}
		int Division(int a, int b)
		{
			System.err.println("The Division result is : " +(a/b));
			return a/b;
		}

}
