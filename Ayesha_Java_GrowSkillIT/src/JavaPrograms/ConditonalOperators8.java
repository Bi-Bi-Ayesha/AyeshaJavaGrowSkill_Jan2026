package JavaPrograms;

public class ConditonalOperators8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
		  int b = 5;
		  int i = 10;
		  int c = 20;
		  
		// System.out.println(a>=b && a!=i++);
		  /*
		   * a>=b -> 10>=5 -> true
		   * a!=i++ -> 10!=10-> False (here new value of i will become 11)
		   * There is an AND operator and both condition should be true hence the answer is FALSE
		   */
		  
		  System.out.println(a>=b && a!=++i);
		  /*
		   * a>=b -> 10>=5 -> true
		   * a!=i++ -> 10!=11-> true (here the i value will become 11 as this is pre increment)
		   * There is an AND operator and both condition should be true hence the answer is TRUE
		   */
		  
		 // System.out.println((a>i && c<=++i)&&(i<c||a>b));
		  /*
		   * a>i -> 10>10 -> false
		   * c<=++i -> is not executed as in && operator 1st condition itself is false
		   * a>i && c<=++i -> false
		   * (i<c||a>b) -> Here this statement is not at all executed as LHS condition is already false
		   * ((a>i && c<=++i)&&(i<c||a>b)) -> False && anything(true or false) -> False
		   */
	}

}
