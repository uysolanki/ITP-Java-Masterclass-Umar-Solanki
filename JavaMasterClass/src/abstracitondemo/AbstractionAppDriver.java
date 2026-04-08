package abstracitondemo;

public class AbstractionAppDriver {

	public static void main(String[] args) {
		Horse horse1=new Horse();	//C c =new C();
		Animal horse2=new Horse();  //P p =new C();
		
		horse1.eat();
		horse1.sleep();
		horse1.run();
		horse1.race();
		
		horse2.eat();
		horse2.sleep();
		horse2.run();

		BengalTiger tiger1=new BengalTiger();
		Tiger tiger2=new BengalTiger();
		Animal tiger3=new BengalTiger();
		System.out.println("______");
		tiger1.eat();
		tiger1.sleep();
		tiger1.run();
	}

}
