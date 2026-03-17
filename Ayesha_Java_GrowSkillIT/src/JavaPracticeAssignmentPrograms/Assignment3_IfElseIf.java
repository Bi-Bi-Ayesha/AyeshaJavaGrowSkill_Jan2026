package JavaPracticeAssignmentPrograms;

public class Assignment3_IfElseIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a=  10;
int b = 20;
int c = 30;
int d = 40;

// to find the greatest num of all

if (a>b && a>c && a>d) {
	
	System.out.println("A is greater");
	
} else if (b>a && b>c && b>d) {
	
	System.out.println("B is greater");
	
} else if (c>a && c>b && c>d) {
	System.out.println("C is greater");
	
}else {
	System.out.println("D is greater");
}
	}

}
