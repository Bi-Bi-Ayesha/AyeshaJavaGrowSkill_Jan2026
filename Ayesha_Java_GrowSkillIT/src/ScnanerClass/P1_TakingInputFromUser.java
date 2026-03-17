package ScnanerClass;

import java.util.Scanner;

public class P1_TakingInputFromUser {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the value of a: ");
		
		int a = s.nextInt();
		
        System.out.println("Enter the value of b: ");
		
		int b = s.nextInt();
		
		System.out.println("Addition of a and b is : "+ (a+b));
		System.out.println("Multiplication of a and b is : "+ (a*b));
		System.out.println("Subtraction of a and b is : "+ (a-b));
		System.out.println("Division of a and b is : "+ (a/b));
		System.out.println("Modulos of a and b is : "+ (a%b));

	}

}
