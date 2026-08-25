package flowcontrolstmts;

public class NIEclass {

	public static void main(String[] args) {
		int score=526;
		
		if(score==500)
		{
			System.out.println("Score value and 500 both are same");
		}
	   else if(score != 500)
		{
			System.out.println("Score value is not equal to 500");
		}
	   else if(score >= 600)
	   {
		   System.out.println("Score value is larger than 600");
	   }
	   else 
	   {
		   System.out.println("Non of the above");
	   }
	}

}
