package oopsdemo;

public class CollegeMgmtApp {

	public static void main(String[] args) {
		Student s1=new Student(18,"Virat",78.5);  //NoArgsConstructor
		Student s2=new Student();  //NoArgsConstructor
		Student s3=new Student();  //NoArgsConstructor
		
		s1.displayStudentDetails();
		System.out.println("---");
		s2.displayStudentDetails();
		System.out.println("---");
		s3.displayStudentDetails();
		System.out.println("---");
		
		Student s4=new Student(s1);
		s4.displayStudentDetails();
	}

}
