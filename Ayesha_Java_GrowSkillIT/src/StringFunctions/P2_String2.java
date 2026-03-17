package StringFunctions;

public class P2_String2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String S1 = " ayesha qa ";
		String S2 = "QA";

		System.out.println(S1.isEmpty());

		System.out.println(S1.concat(S2));

		System.out.println(S1 + S2);

		System.out.println(S1.charAt(0));
		
		System.out.println(S1.indexOf("a"));
		
		System.out.println(S1.indexOf("qa"));
		
		System.out.println(S1.lastIndexOf("a"));
		
		//Question to find the value of mid a ?? -- To be checked later
		
		// to find index value of character which is not present in String
		
		System.out.println(S1.lastIndexOf('z'));
		
		System.out.println(S1);
		
		System.out.println(S1.trim());
		
		System.out.println(S1.replace("s", "$"));
		
		System.out.println(S1.replace("s", "$").replace("qa", "QA").replace("Z", "z"));
		

	}

}
