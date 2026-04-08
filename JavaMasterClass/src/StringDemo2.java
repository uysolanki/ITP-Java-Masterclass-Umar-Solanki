import java.util.Scanner;

public class StringDemo2 {

	public static void main(String[] args) {
		String name="Virat";
		
		System.out.println(name.length());
		
		System.out.println(name.toLowerCase());
		System.out.println(name.toUpperCase());
		
		System.out.println(name.charAt(3));
		
		System.out.println(name.indexOf('i'));
		
		String name1=name.substring(1, 4);
		System.out.println(name1);
		
		if(name.startsWith("A"))
			System.out.println("String starts with A");
		else
			System.out.println("String does not starts with A");
		
		
		String email1="abc@gmail.com";
		String email2="abc@hotmail.com";
		
		if(email2.endsWith("gmail.com"))
				System.out.println("Valid Gmail Address");
		else
			System.out.println("InValid Gmail Address");
		
		
		String sentance = "I like java programming";
		System.out.println(sentance.contains("php"));
		
		sentance=sentance.replace("java", "PHP");
		System.out.println(sentance);
		
		String name2="  Virat  ".trim();		//Virat
		System.out.println(name2.length()); //5
		
		
		String name3=null;  //no String at all
		String name4="";    //String is present but its length =0
		
		System.out.println(name4.length());
		name3.length();     //throw a NullPointerException
		
		//format
		
		
	}

}
