package Constructors;

public class P3_Student_PC {
	
	int age;
	
	String name;

	public P3_Student_PC(int Age, String Name) {
		
		age = Age;
		name = Name;
		
	}

	public void display() {
		
		System.out.println("Name is : "+ name);
		System.out.println("Age is : " + age);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		P3_Student_PC S = new P3_Student_PC(20, "Ayesha");
		P3_Student_PC S1 = new P3_Student_PC(30, "Ayesha");
S.display();
S1.display();
	}

}
