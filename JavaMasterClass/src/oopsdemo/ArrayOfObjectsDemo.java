package oopsdemo;

public class ArrayOfObjectsDemo {

	public static void main(String[] args) {
		
		
		
		Student batch[]=new Student[3];
		
		batch[0]=new Student();	//NoArgsConstructor
		batch[1]=new Student(18,"Virat",78.5); //AllArgsConstrucor
		batch[2]=new Student(45,"Rohit",87.5); //AllArgs
		
		
		batch[0].displayStudentDetails(); //1 Raj 40.0
		batch[1].displayStudentDetails(); 
		batch[2].displayStudentDetails(); 
		
		
//		System.out.println(batch[0].getStudentName());
//		System.out.println(batch[1].getStudentName());
//		System.out.println(batch[2].getStudentName());
		
		for(int i=0;i<batch.length;i++)								//i		batch[i]
		{															//0		batch[0]
			System.out.println(batch[i].getStudentName());			//1     batch[1]
		}															//2     batch[2]
																	//3
		
		
		//double totalPer=batch[0].getPer() + batch[1].getPer() + batch[2].getPer() + .. + ..;
		
		double totalPer=0.0;
		for(int i=0;i<batch.length;i++)								//i		batch[i]
		{															//0		batch[0]
			totalPer= totalPer+ batch[i].getPer();					//1     batch[1]
		}
		double avgPer=totalPer/batch.length;						//totalPer			i
																	//0.0				0		40
		System.out.println("Total Per" + totalPer);					//40.0				1       78.5
		System.out.println("Avg Per" + avgPer);						//118.5				2       87.5
																	//206.0				3
	}

}
