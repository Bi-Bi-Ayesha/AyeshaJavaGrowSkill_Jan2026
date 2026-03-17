package StringFunctions;

public class P12_PracticeQuestions {

	public static void main(String[] args) {
		
		String a = "abcd";
		String b = "xyz";
		String c = "abcd xyz 1234 4567";
		
		//Question 1 : len of var a should be greater than b and should be less than c
		
		if(a.length()>b.length() && a.length()<c.length()) {
			
			System.out.println("Condition 1 is true");
		}
		else {
			System.out.println("Condition 1 is false");
		}

		//question 2 : concat a and b variables and verify the length should be less than c or greater than 5
		
       if(a.concat(b).length() < c.length() || a.concat(b).length()>5) {
			
			System.out.println("Condition 2 is true");
		}
		else {
			System.out.println("Condition 2 is false");
		}
       
       //question 3 : variable a should starts with ab and variable b should not ends with yz
       
       if(a.startsWith("ab") && b.endsWith("yz")==false){
			
			System.out.println("Condition 3 is true");
		}
		else {
			System.out.println("Condition 3 is false");
		}
       
       //question 4 : c var should contain space and not contain 9
       
       if(c.contains(" ") && c.contains("9")==false){
			
			System.out.println("Condition 4 is true");
		}
		else {
			System.out.println("Condition 4 is false");
		}
       
     //question 5 : 7th position in c variable should be y or z and k should be availbel in 10th or 11th position 
       
       if(c.charAt(7)=='y' || c.charAt(7)=='z' && c.charAt(10)=='k' || c.charAt(11)=='k') {
    	   
    	   System.out.println("Condition 5 is true");
		}
		else {
			System.out.println("Condition 5 is false");
		}
       
       //Question 6 : split c variable into multiple string with space and array should be of length 4 0r 5
       
       String[] arr = c.split(" ");
       
       if(arr.length==4 || arr.length==5){
    	   
    	   System.out.println("Condition 6 is true");
		}
		else {
			System.out.println("Condition 6 is false");
		}
       
		/*
		 * question 7 : After split verify the first string(index) of the c variable
		 * should be same as a variable //and should not be same as 3rd string index of
		 * the C variable
		 */    
       if(arr[0].equals(a) && arr[0].equals(c)==false){
    	   
    	   System.out.println("Condition 7 is true");
		}
		else {
			System.out.println("Condition 7 is false");
		}
       
       }
	}


