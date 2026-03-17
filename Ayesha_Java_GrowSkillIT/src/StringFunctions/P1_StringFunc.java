package StringFunctions;

public class P1_StringFunc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "Manas QA";
		String s2 = "Java QA";
		
		if(s1.length() > s2.length() && s1.startsWith("J")) {
			
			System.out.println("Pass");
		}
		
		else {
			
			System.out.println("Fail");
		}

	}

}
