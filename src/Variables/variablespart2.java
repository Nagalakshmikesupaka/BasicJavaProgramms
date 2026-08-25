package Variables;

public class variablespart2 {

	
		int studentid;
		String email;
		int number;
		int marks;
		static String cource;
		
		void student1()
		{
		
			System.out.println("The studentid is:"+studentid);
			System.out.println("The student email :"+email);
			System.out.println("The student number :"+number);
			System.out.println("The student marks :"+marks);
			System.out.println("the cource is :"+cource);
			
		}
		public static void main(String[] args) {
			System.out.println("-----First student detailes-----");
			variablespart2 s1 =new variablespart2();
			s1.student1();
			 
			System.out.println("-----Secound student detailes-----");
			variablespart2 s2 =new variablespart2();
			s2.marks= 452;	
			s2.studentid=869;
			s2.email="abc@gmail.com";	
			s2.number=589652565;
			//s2.marks= 452;		
			s2.student1();
			
			System.out.println("-----Third student detailes-----");
			variablespart2 s3 =new variablespart2();
			s3.studentid=869;
			s3.email="abc@gmail.com";	
			s3.student1();
			//s3.percentage=5241; //percentage cannot be resolved or is not a field
			
			System.out.println("-----Fourth student detailes-----");
			variablespart2 s4 =new variablespart2();
			
			s4.student1();
			
			System.out.println("-----Fifth student detailes-----");
			variablespart2 s5 =new variablespart2();
			s5.studentid=869;
			s5.student1();
			
			System.out.println("------After change the studentid------");
			s5.studentid=900;
			s5.cource="Automation testing";
			s5.student1();
					
			
			
	}
		

}
