package streamapidemo;

import java.util.ArrayList;
import java.util.List;

import collectiondemo.Student;

public class ImperitiveStyleDemo {

	public static void main(String[] args) {
		Student s1=new Student(18,"Virat",78.5);
		Student s2=new Student(1,"Rahul",87.5);
		Student s3=new Student(45,"Rohit",68.5);
		
		List<Student> students=new ArrayList();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		
		System.out.println(students);
		

		//Step 1 : decalre the output list
		List<String> studentName=new ArrayList();
		
		//Step 2: iterate over the collection
		
		for(Student student:students)
		{
			String name=student.getStudentName();		//step 3 : get the student name
			
			studentName.add(name);						//step 4 : add the name to the result list
		}
		
		
		System.out.println(studentName);			// Virat MIT
													// Rahul MIT
		
		for(String name:studentName)
		{
			System.out.println( name + " MIT");
		}
		
	}

}

//[Virat,Rahul,Rohit]
