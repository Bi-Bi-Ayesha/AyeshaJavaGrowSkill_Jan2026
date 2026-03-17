package StringFunctions;

public class P3_String_Split {

	public static void main(String[] args) {
		
		String s = "Ayesha Java and Selenium Classes";
		
		String[] arr = s.split(" "); //donot use this if complete string has to reversed word by word
		
		//String[] arr = s.split("a");
		
		System.out.println(s);
		System.out.println(arr[2]);
		System.out.println(arr[0]);
		
	}
}