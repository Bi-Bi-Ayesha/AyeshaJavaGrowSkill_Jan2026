package JavaPrograms;

public class Prog13_IfElseIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10;
		int b = 15;
		int c = 20;
		
		if (a>b && a>c) {
			
			System.out.println("a is greater");
		}
		else if(b>c) { // HERE WE are not comparing b with a as its already compared in above condition
			System.out.println("b is greater");
		}
		
		else {
			System.out.println("c is greater");
		}
	}

}
