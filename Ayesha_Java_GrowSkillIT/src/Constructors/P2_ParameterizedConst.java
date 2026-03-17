package Constructors;

public class P2_ParameterizedConst {
	
	
		//Creating Variables
		
	int a; int b;
		
		//Parameterized Constructor creation
		
		public P2_ParameterizedConst(int m1, int m2) {
			
			a=m1;
			
			b=m2;
		}
	
		//Creating non static methods
		
		public void total() {
			
			System.out.println((a+b));
		}
		
        public void percentage() {
			
			System.out.println((a+b)/2);
		}
		
		
			

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		P2_ParameterizedConst s1 = new P2_ParameterizedConst(80,90);
		
		s1.total();
		
		s1.percentage();
		
		P2_ParameterizedConst s2 = new P2_ParameterizedConst(100,90);
		
		s2.total();
		s2.percentage();

	}

}
