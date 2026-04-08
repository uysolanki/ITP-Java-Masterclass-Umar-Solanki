package staticdemo;

public class DriverApp {

	public static void main(String[] args) {
		Student.displayclassStrength();		//60
		Student.displayCollegeName();
		
		Student stud1=new Student(18,"Virat",78.5);
		Student stud2=new Student(45,"Rohit",78.5);
		Student stud3=new Student(1,"Rahul",78.5);
		stud1.displayStudentDetails();
		
		stud1.displayclassStrength();		//60
		stud2.displayclassStrength();      //60
		stud3.displayclassStrength();       //60
		

	}

}
