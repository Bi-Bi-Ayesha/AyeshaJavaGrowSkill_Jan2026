package JavaPracticeAssignmentPrograms;

import java.util.Scanner;

public class While_Factorial_ScannerClass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the  number : ");
		
		int num = sc.nextInt();
		
		int f = 1;
		
		while(num!=0) {
			
			f=f*num;
			num--;
		}
		
		System.out.println("The factorial of given number is : "+f);
	}

}
