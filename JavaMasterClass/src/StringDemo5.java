import java.util.Scanner;

public class StringDemo5 {

	public static void main(String[] args) {
		String name="Virat";
		String name1="Virat";
		
		String name2=new String("virat");
		String name3=new String("Virat");
		
		
		System.out.println(name.equalsIgnoreCase(name2)); //content is same True
		
		System.out.println(name==name2);	//add comp add is not same false
	}

}

/*

Option A
Tie 500       
Belt 700       
Trouser 1500      
Laptop 30000     
Total 32700  

Option B
Tie	500       
Belt 	700       
Trouser 1500      
Laptop 	30000     
Total 	32700 

*/