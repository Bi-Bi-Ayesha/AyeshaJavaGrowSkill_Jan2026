package Constructors;

public class P4_Add2Nums_PC {
	
	
	int a;
	int b;
	

	public P4_Add2Nums_PC(int num1, int num2) {
		
		a =num1;
		b= num2;
	
		
	}

	
	public void add() {
		System.out.println("The sum of 2 numbers is : " + (a+b));
		
	}
	public static void main(String[] args) {
		P4_Add2Nums_PC num = new P4_Add2Nums_PC(50,800);
		
		num.add();

	}

}
