package StringFunctions;

public class P10_String_SplitInterviewQues {

	public static void main(String[] args) {
		String S = " Tomorrow";
		String S2 = "";
		
		String[] arr = S.split("");
		
		
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i].equals("o")) {
				S2=S2+"$";
				
			}
			
			else {
				S2=S2+arr[i];
			}
		}
		
		System.out.println(S2);

	}

}
