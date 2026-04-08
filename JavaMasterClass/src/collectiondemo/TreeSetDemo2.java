package collectiondemo;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo2 {

	public static void main(String[] args) {
		Student s1=new Student(18,"Virat",78.5);
		Student s2=new Student(1,"Rahul",87.5);
		Student s3=new Student(45,"Alice",98.5);
		
		Set<Student> syStudents= new TreeSet();
		
		syStudents.add(s1);
		syStudents.add(s2);
		syStudents.add(s3);
		
		for(Student student:syStudents)
		{
			System.out.println(student);
		}
		
		
		Student s11=new Student(18,"Virat",78.5);
		Student s22=new Student(1,"Rahul",87.5);
		Student s33=new Student(45,"Alice",98.5);
		
		Set<Student> syStudentsAttendance= new TreeSet();
		
		Set<Student> syStudentsMarkList= new TreeSet();
	}

}
