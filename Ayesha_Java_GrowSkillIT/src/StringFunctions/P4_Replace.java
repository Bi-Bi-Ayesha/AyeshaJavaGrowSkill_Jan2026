package StringFunctions;

public class P4_Replace {

	public static void main(String[] args) {
		String s = "Ayesha Java and Selenium Classes";
		//String is immuatable, cannot be replaced but can be updated
		System.out.println(s.replace("a","@"));
		System.out.println(s.replace("Java", "JAVAPROGRAMMING"));
		System.out.println(s.replace("Dev", "QA"));// As DEV is not present in S string, there will not be any updation
		
	}

}
