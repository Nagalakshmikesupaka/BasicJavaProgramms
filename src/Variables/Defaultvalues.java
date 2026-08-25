package Variables;

public class Defaultvalues {
		byte a;
		short s;
		int w;
		double j;
		float g;
		char u;
		String o;
		boolean d;
		long e;
	
		void local()
		{
		
		System.out.println("the value of byte:"+a);
		System.out.println("the value of short:"+s);
		System.out.println("the value of int:"+w);
		System.out.println("the value of double :"+j);
		System.out.println("the value of float:"+g);
		System.out.println("the value of char:"+u);
		System.out.println("the value of String :"+o);
		System.out.println("the value of boolean :"+d);
		System.out.println("the value of long :"+e);
		
		
		}
		public static void main(String[] args)
		{
			Defaultvalues d1=new Defaultvalues();
			d1.local();
			
	}

}
