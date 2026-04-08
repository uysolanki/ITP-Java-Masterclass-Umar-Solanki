package polymorphismdemo;

public class OverridingDemo {

	public static void main(String[] args) {
		//method belongs to the object
		Amitabh a1=new Amitabh();
		a1.home();
		
		System.out.println("----");
		Abhishek a2=new Abhishek();
		a2.home();
		a2.car();
		
		System.out.println("****");
		Amitabh a3=new Abhishek();
		//ref      obj
		a3.home();	//New Jalsa


	}

}
