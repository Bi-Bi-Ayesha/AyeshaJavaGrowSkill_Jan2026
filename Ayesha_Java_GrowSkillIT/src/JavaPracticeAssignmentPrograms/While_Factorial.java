package JavaPracticeAssignmentPrograms;

public class While_Factorial {

	public static void main(String[] args) {
		
		int num =6;
		
		int f = 1;
				
				
				while (num!=0) {
					
					f=f*num;
					
					num--;
				}
 System.out.println("Factorial of num is : " +f);
	}

}
