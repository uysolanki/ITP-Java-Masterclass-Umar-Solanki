package collectiondemo;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo4 {

	public static void main(String[] args) {
		
		Student s1=new Student(18,"Virat",78.5);
		Student s2=new Student(1,"Rahul",87.5);
		Student s3=new Student(45,"Rohit",68.5);
		
		List<Student> fyStudents=new ArrayList();
		fyStudents.add(s1);
		fyStudents.add(s2);
		fyStudents.add(s3);
		Student stud1=fyStudents.get(0);
		System.out.println(stud1);
		System.out.println(stud1.getStudentName());
		
		System.out.println("-----");
		for(int i=0;i<fyStudents.size();i++)
		{
			System.out.println(fyStudents.get(i).getStudentName());
		}
		
		
		System.out.println("****");
		for(Student student:fyStudents)
		{
			System.out.println(student.getStudentName());
		}
		
		double sum=0;
		System.out.println("****");
		for(Student student:fyStudents)
		{
			sum+=student.getPer();
		}
		
		System.out.println("Average " +sum/fyStudents.size());
		
	}

}
