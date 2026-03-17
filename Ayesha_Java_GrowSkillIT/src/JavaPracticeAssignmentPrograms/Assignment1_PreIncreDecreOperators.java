package JavaPracticeAssignmentPrograms;

public class Assignment1_PreIncreDecreOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
		int b = 5;
		int c = 20;
		int i = 10;
		
		System.out.println(a++ + b-- + 20 + b-- + i--);
		/*
		 * a++ value is 10 and in backend its 11
		 * b-- value is 5 and in backend its 4 
		 * b-- value is now 4 and in backend its 3
           i -- value is 10 and i value is 9 in backend
		 * 10+5+20+4+10 = 49
		 */
		
		System.out.println(a-- + b-- + i-- + c-- + a--);
		/* a-- -> Value printed will be 11 and in backend 10 
		 * b-- -> Value printed will be 3 and in backend 2
		 * i-- -> Value printed will be 9 and in backend 8
		 * c-- -> Value printed will be 20 and in backend 19
		 * a-- -> Value printed will be 10 and in backend 09
		 * answer = 11+3+9+20+10 = 53
		 * */
		
		System.out.println(c-- - b);
		/* c-- -> Value printed will be 19 and in backend 18 
		 * b -> 2
		 * answer = 19 - 2 = 17
		 * */
		
		System.out.println(b-- + b++ + i++ + 10);
		/* b-- -> Value printed will be 2 and in backend 1
		 * b++ -> Value printed will be 1 and in backend 2
		 * i++ -> Value printed will be 8 and in backend 9
		 * answer = 2+1+8+10=21
		 * */
		
		System.out.println(a+b+c+i);
		/* 
		 * answer = 9+2+18+9 = 38
		 * */
	}

}
