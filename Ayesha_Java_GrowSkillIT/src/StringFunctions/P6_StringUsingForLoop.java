package StringFunctions;

public class P6_StringUsingForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Ayesha Java and Selenium Classes";
		String[] arr = s.split(" ");
		
		for(int i =0; i<arr.length; i++) {
			
			//System.out.println(arr[i]);
			//System.out.print(arr[i]);
			System.out.print(arr[i] + " ");
		}
	}

}
