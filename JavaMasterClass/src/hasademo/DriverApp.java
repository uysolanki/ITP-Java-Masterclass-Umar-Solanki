package hasademo;

public class DriverApp {

	public static void main(String[] args) {
		Engine e1=new Engine(1000, 10, "Petrol", "Honda");
		//Engine e2=new Engine(1500, 15, "Diesel", "Toyota");
		
		Engine e2=new Engine();
		e2.setEngineCC(1500);
		e2.setEngineLiter(15);
		e2.setEngineType("Diesel");
		e2.setEngineMfg("Toyota");
		
		Gear g1=new Gear(6, "Manual", "Tata");
		Gear g2=new Gear(8, "Automatic", "Tesla");
		
		Car c1=new Car("Amaze", "Honda", 100.0, "White", e1, g1); //Constructor Dependency Injection
		
		Car c2=new Car();
		c2.setColor("Black");
		c2.setEngine(e2);   //Setter Dependency Injection
		c2.setGear(g2);
		c2.setMfgName("Toyota");
		c2.setModelName("Fortuner");
		c2.setPrice(200.0);
		
		
		System.out.println(c1);
		System.out.println(c2);
		

	}

}
