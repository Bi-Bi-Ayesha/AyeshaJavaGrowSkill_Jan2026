package JavaPrograms;

public class Prog15_IfElseIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a = 10;
int b = 20;
int c = 30;
int d = 40;

int max = a;

if (b>max) {
	max = b;
}
if (c>max) {
	
	max = c;
}

if (d>max) {
	
	max = d;
}

	
	System.out.println("Greater number is :" +max);
}
	
}
