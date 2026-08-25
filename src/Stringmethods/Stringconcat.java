package Stringmethods;

public class Stringconcat {

	public static void main(String[] args) {
		String s1="Good";
		String s2=" Morning";
		String s3=s1.concat(s2).concat(" To All").concat(" My friends");
		//String s4= s1+s2+s3;
		String s4=s1.concat(s2);
		System.out.println(s3);
		
	}

}
