package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class InsertUsingPreparedStatement {

	public static void main(String[] args) throws Exception
	{ 
		Connection connection = MySqlDatabaseConnectionMasterClass.getConnection();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter emp number");		//63
		int a=sc.nextInt();
		
		System.out.println("Enter emp name");		//Surya
		String b=sc.next();
		
		System.out.println("Enter emp salary");		//1200
		int c=sc.nextInt();	
		
		String query="insert into emp values(?,?,?)";
		
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setInt(1, a);
		ps.setString(2, b);
		ps.setInt(3, c);
		
		int rows=ps.executeUpdate();
		if(rows>0)
			System.out.println(rows + "Records Inserted");
		else
			System.out.println("No Record Inserted");
		

		
		ps.close();
		connection.close();
		
	
	}

}


/*
create table emp(
eno int(5) primary key,
ename varchar(10),
sal int(5));
*/