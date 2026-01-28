package conditional_statements;

public class Grades {
	public static void marks_check(char ch) {
		if (ch=='A' || ch=='a') {
			System.out.println("Marks between 76 to 100");
		}
		else if (ch=='B' || ch=='b') {
			System.out.println("Marks between 51 to 75");
		}
		else if(ch=='C' || ch=='c') {
			System.out.println("Marks between 36 to 50");
		}
		else if(ch=='D' || ch=='d') {
			System.out.println("Marks between 0 to 35");
		}
		else {
			System.out.println("Invalid Marks");
		}
	}
	public static void main(String[] args) {
		marks_check('E');
	}

}
