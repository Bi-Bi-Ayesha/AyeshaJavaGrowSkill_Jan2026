package Java_Break_Switch;

public class P2_Break_InForLoop {

	public static void main(String[] args) {

		for(int i=1; i<100;i=i+2) {
			
			if(i%2==0) {
				break;
				
			}
			
			System.out.println("The value of i is : " +i);
		}

	}

}
