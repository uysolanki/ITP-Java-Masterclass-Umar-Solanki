package exceptiondemo;

public class ConstructorExceptionDemo {

	public static void main(String[] args) {
		try
		{
		Student s1=new Student(-1,"Virat",78.5);
		s1.displayStudentDetails();
		}
		catch(Exception ex1)
		{
			System.out.println(ex1.getMessage());
		}

	}

}
