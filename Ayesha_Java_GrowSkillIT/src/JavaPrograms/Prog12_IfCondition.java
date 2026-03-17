package JavaPrograms;

public class Prog12_IfCondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10;
		int b = 20;

		
		if (a!=b) { // this is not printed as condition is not satisfied
			
			System.out.println("a is not equal to b");
		}
		
		if(a==b) { // this is printed as condition is satisfied
			System.out.println("a is equal to b");
		}
		
		if(a==b || a<60) { // this is printed as condition is satisfied
			System.out.println("This condition is true");
		}
		
		if(a==b && a<60) { // this is not printed as condition is not satisfied
			System.out.println("This condition is true");
		}
	}

}
