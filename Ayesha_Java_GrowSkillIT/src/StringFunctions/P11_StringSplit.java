package StringFunctions;

public class P11_StringSplit {

	public static void main(String[] args) {
		String S = " Tomorrow";
		String S2 = "";
		
		String[] arr = S.split("");
		
		for(int i=0; i<arr.length; i++) {
			
			if (arr[i].equals("o")) {
				
				S2=S2+"$";
			}
			
			else {
				
				S2=S2+arr[i];
				
			}
			
		}
		
		System.out.println(S2);
	}

}
