import java.util.Scanner;

public class StringDemo4 {

	public static void main(String[] args) {
		String name="Raj";
		System.out.println(name);
	
		String name1=name.concat("kumar");
		System.out.println(name1);
		
		StringBuffer name2=new StringBuffer("Rohit");
		System.out.println(name2);
		name2.append("Sharma");
		System.out.println(name2);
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