package JavaPrograms;

public class Prog28_Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 121;
		int Reverse = 0;
		
		for (;num !=0;  num=num/10);{
			int digit =num%10;
			Reverse= Reverse*10+digit;
		}
		
if(num==Reverse) {
	
	System.out.println("it is a palindrome ");
}
else {
	System.out.println("it is not a palindrome ");
}
	}

}
