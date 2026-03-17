package JavaPracticeAssignmentPrograms;

public class OperatorsPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a =5; int b = 3; int c = 4;

System.out.println(a++ + ++b + c--);
/*
 * a++ -> Use 5 and store incremented value 6
 * ++b -> increment to 4 and use 4
 * c-- -> Use 4 and store the decremented value 3
 * (a++ + ++b + c--) -> 5+4+4 
 * First Output -> 13
 * */
 
System.out.println(a + b + c);
/*
 * a -> 6
 * b -> 4
 * c ->3
 * (a + b + c) -> 13
 * Second output -> 13
 */

//Final Values 
/*
 * a = 6
 * b = 4
 * c = 3
 */

	}

}
