package Constructors;

public class P5_AreaOfRect_PC {
     
	int l;
	int b;
	
	public P5_AreaOfRect_PC(int length, int breadth) {
		l = length;
		b = breadth;
	}
	
	public void area() {
		
		System.out.println("Area of Rectangle is : " + (l*b));
	}

	public static void main(String[] args) {
		
		P5_AreaOfRect_PC a = new P5_AreaOfRect_PC(20,40);
		a.area();

	}

}
