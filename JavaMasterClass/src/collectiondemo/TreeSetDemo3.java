package collectiondemo;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo3 {

	public static void main(String[] args) {
		Student s1=new Student(18,"Virat",78.5);
		Student s2=new Student(1,"Rahul",87.5);
		Student s3=new Student(45,"Alice",98.5);
	
		
		Set<Student> syStudentsAttendance= new TreeSet(new RnoComparator());
		syStudentsAttendance.add(s1);
		syStudentsAttendance.add(s2);
		syStudentsAttendance.add(s3);
		System.out.println("----Attendance---");
		for(Student student:syStudentsAttendance)
		{
			System.out.println(student);
		}
		
		Set<Student> syStudentsMarkList= new TreeSet(new PerComparator());
		syStudentsMarkList.add(s1);
		syStudentsMarkList.add(s2);
		syStudentsMarkList.add(s3);
		
		System.out.println("----Marklist---");
		for(Student student:syStudentsMarkList)
		{
			System.out.println(student);
		}
	}

}
