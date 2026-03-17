package JavaPracticeAssignmentPrograms;

public class Assignment4_StringClass {

	public static void main(String[] args) {
		String a = "abcdef";
		String b = "xyz1234";
		String c = "abcxy";

		// Question 1 : To verify the length of a is greater than c and a is less than b

		if (a.length() > c.length() && a.length() < b.length()) {

			System.out.println("Condition 1 is true");
		}

		else {

			System.out.println("Condition 1 is false");
		}

		// Question 2 : To verify if a variable is not same as B and C variable

		if (!a.equals(b) && !a.equals(c)) {

			System.out.println("Condition 2 is true");
		}

		else {

			System.out.println("Condition 2 is false");
		}

		// Question 3 : to verify C is same as A irrespective of case

		if (c.equalsIgnoreCase(a)) {

			System.out.println("Condition 3 is true");
		}

		else {

			System.out.println("Condition 3 is false");
		}

		// Question 4 : A variable should contain cd and not xy

		if (a.contains("cd") && !a.contains("xy")) {

			System.out.println("Condition 4 is true");
		}

		else {

			System.out.println("Condition 4 is false");
		}

		// Question 5 : Convert B in upper case and verify it should contains Z and not
		// contains z

		// System.out.println(b.toUpperCase().contains("Z"));

		// System.out.println(!b.toUpperCase().contains("z"));

		if (b.toUpperCase().contains("Z") && !b.toUpperCase().contains("z")) {

			System.out.println("Condition 5 is true");
		}

		else {

			System.out.println("Condition 5 is false");

		}
	}

}
