package conditional_statements;

public class GradeCheck {
	public static void check_marks(int marks) {
		if (marks>=76 && marks<=100) {
			System.out.println("A GRADE");
		} else if (marks>=51 && marks<=75) {
			System.out.println("B GRADE");
		} else if (marks>=36 && marks<=50) {
			System.out.println("C GRADE");
		} else if (marks>=0 && marks<=35) {
			System.out.println("D GRADE");
		}
		else {
			System.out.println("Failed");
		}
	}
	public static void main(String[] args) {
		check_marks(-66);
           
	}

}
