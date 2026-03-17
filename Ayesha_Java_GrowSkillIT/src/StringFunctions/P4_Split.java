package StringFunctions;

public class P4_Split {

	public static void main(String[] args) {
		
		String s = "Ayesha Java and Selenium Classes";
		
		//String[] ->String array the return type of split method
		//arr is the variable, it can be any other name as well
		//s is the String variable declared above
		// Split is the method used to split the string at any point mentioned in this method, below its spliting using space
		String[] arr = s.split(" ");
		
		System.out.println(arr[3]);
		
	}

}
