package schoolfeeapp;

public class DriverApp2 {

	public static void main(String[] args) {
		double discount=0;
		Student stud1=new DayScholar(101, "Alice", "Btech", 80000, 10000);
		Student stud2=new Hostelite(102, "Ben", "BCS", 40000,20000);
		
		Student batch[]=new Student[2];
		batch[0]=stud1;
		batch[1]=stud2;
		
		
		for(int i=0;i<batch.length;i++)
		{
			batch[i].displayStudentDetails();
		}
				
	}

}
