package Constructors;

public class P6_DisplayNum_PC {
	
	int n;

	public P6_DisplayNum_PC(int num) {
		n=num;
	}
	
	public void display() {
		
		System.out.println("Display num :  " +n);
	}

	public static void main(String[] args) {
		P6_DisplayNum_PC number = new P6_DisplayNum_PC(50);
		number.display();

	}

}
