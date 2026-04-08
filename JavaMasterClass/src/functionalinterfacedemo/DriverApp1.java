package functionalinterfacedemo;

public class DriverApp1 {

	public static void main(String[] args) {
		StringWork sw1=(str)->str.toUpperCase();
		
		System.out.println(sw1.convertToUpper("mahendra singh dhoni"));

		StringWork sw2=DriverApp1::convertTU;
		
		System.out.println(sw2.convertToUpper("Virat Kohli"));
	}

	
	public static String convertTU(String str)
	{
		return str.toUpperCase();
	}
}
