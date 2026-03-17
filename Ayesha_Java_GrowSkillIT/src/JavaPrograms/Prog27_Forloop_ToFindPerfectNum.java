package JavaPrograms;

public class Prog27_Forloop_ToFindPerfectNum {
	
	public static void main(String[] args) {
		
		//Perfect number = 6 -> Divisor is 3,2,1 -> 3=2+1 = 6 -> it is a perfect number
		
		
		int num = 8;
		
		int sum = 0;
		
		for(int i =1; i<num; i++ ) // for(int i =1; i<num/2; i++) -> this condition needs to be explained
			{
			
			if(num%i==0) 
				
				sum = sum + i;
			}
		
		
		if(sum==num) {
			System.out.println(num +" is perfect num");
		}
			else {
				System.out.println(num + " is not a perfect number");
			}
		
	}
}

	

