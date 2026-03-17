package JavaPrograms;

public class Prog15_SwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10;
		int b = 20;
		int c = (b-a);
		
		switch(c){
		case 1 :
			System.out.println("C value is 1");
			break;
			
		case 2 :
			System.out.println("C value is 2");
			break;
			
		case 3 :
			System.out.println("C value is 3");
			break;
			
		case 10 :
			System.out.println("C value is 10");
			break;
			
			default:
				System.out.println("C value is out of range");
			
		}

	}

}
