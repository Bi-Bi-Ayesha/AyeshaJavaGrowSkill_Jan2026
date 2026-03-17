package JavaPracticeAssignmentPrograms;

public class ForLoop_Factorial {

	public static void main(String[] args) {
		//factorial of 5 = 5*4*3*2*1
		
		int num =5;
		int f = 1;
		
		for (int i =num ;  i >= 1 ; i--) {
			
			f = f*i;
			
		}
		
		System.out.println("Factorial of number 5 : " +f);

	}

}
