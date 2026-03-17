package JavaPracticeAssignmentPrograms;

public class Assignment2PrePost_IncreDecreOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
				int a = 10;
				int b = 5;
				int c = 20;
				int i = 10;
				
				System.out.println(i++ + --b + b++ + a++ + c++);
				/* i++ -> Value printed will be 10 and in backend 11
				 * --b -> Value printed will be 4 and in backend 4
				 * b++ -> Value printed will be 4 and in backend 5
				 * a++ -> Value printed will be 10 and in backend 11
				 * c++ -> Value printed will be 20 and in backend 21
				 * answer = 10+4+4+10+20 = 48
				 * */

				System.out.println(i-- + --i + c-- + b++);
				/* i-- -> Value printed will be 11 and in backend 10
				 * --i -> Value printed will be 9 and in backend 9
				 * c-- -> Value printed will be 21 and in backend 20
				 * b++ -> Value printed will be 5 and in backend 6
				 * answer = 11+9+21+5 = 46
				 * */
				
				System.out.println(--a + --b + c++);
				/* --a -> Value printed will be 11 and in backend 10
				 * --b -> Value printed will be 5 and in backend 5
				 * c++ -> Value printed will be 20 and in backend 21
				 * answer = 11+5+20 = 35
				 * */
				
				System.out.println(a-- + b-- + --b + b-- + c--);
				/* a-- -> Value printed will be 10 and in backend 9
				 * b-- -> Value printed will be 5 and in backend 4
				 * --b -> Value printed will be 3 and in backend 3
				 * b-- -> Value printed will be 3 and in backend 2
				 * c-- -> Value printed will be 21 and in backend 20
				 * answer = 10+5+3+3+21=42
				 * */
				
				System.out.println(a*b);
				/* a -> 9
				 * b -> 3
				 * answer = 9*3=18
				 * */
	}

}
