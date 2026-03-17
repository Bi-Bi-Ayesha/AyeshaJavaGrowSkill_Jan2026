package ScnanerClass;

import java.util.Scanner;

public class P2_MultiplyOf3Numbers {

	public static void main(String[] args) {
 Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the value of a: ");
		
		int a = s.nextInt();
		
        System.out.println("Enter the value of b: ");
		
		int b = s.nextInt();
		
        System.out.println("Enter the value of c: ");
		
		int c = s.nextInt();
		
		System.out.println("Multiplication of a, b & c is : "+ (a*b*c));
	}

}
