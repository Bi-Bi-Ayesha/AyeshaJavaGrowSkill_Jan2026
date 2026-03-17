package StringFunctions;

public class P7_StringReverse {

	public static void main(String[] args) {
		String s = "Ayesha Java and Selenium Classes";
		String[] arr = s.split(" ");
		
		for(int i=arr.length-1; i>=0; i--) {
			
			System.out.println(arr[i]);
		}

	}

}
