package JavaPracticeAssignmentPrograms;

import java.util.Scanner;

public class Palindrome_UsingWhile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number : ");

		int num = sc.nextInt();

		// First reverse the number -> 121

		int rem;
		int sum = 0;
		
		int temp =num;

		while (num != 0) {

			rem = num % 10;
			sum = sum * 10 + rem;
			num = num / 10;
		}

		System.out.println("The reverse of the given num is : " +sum);
		
		if (sum == temp) {

			System.out.println("the given number is palindrome");
		}

		else {
			System.out.println("the given number is not a palindrome");
		}

	}

}
