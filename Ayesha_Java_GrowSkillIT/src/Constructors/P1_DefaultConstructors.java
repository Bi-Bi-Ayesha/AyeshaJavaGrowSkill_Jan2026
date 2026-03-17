package Constructors;

public class P1_DefaultConstructors {
	// Default constructor is without having any arguments
	public P1_DefaultConstructors() {
		
		System.out.println("This is constructor");
		
	}
	
	//Creating non static method
	public void m1() {
		
		System.out.println("This is method");
	}
	
	

	public static void main(String[] args) {
		
		//calling non static method m1 by creating object
		
		P1_DefaultConstructors obj = new P1_DefaultConstructors();
		
		obj.m1();
		
		//No need to call constructor,only creating object is enough
		

		
	}

}
