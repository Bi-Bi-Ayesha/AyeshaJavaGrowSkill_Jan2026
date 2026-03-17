package ScnanerClass;

import java.util.Scanner;

public class P3_PrintFullName {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your First Name : ");
		
	    String fn =sc.nextLine();
	    
        System.out.println("Enter your Last Name : ");
		
	    String ln =sc.nextLine();
	    
        System.out.println("Enter your Age : ");
		
	    int age =sc.nextInt();
	    
	    System.out.println("Full Name is : " + fn.concat(ln));
	    System.out.println("Full Name is : " + fn+" "+ln);
	    System.out.println("Full Name is : " + fn+" " +ln + " and age is : " +age);
		
	}

}
