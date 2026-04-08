package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteUsingPreparedStatement {

	public static void main(String[] args) throws Exception
	{ 
		Connection connection = MySqlDatabaseConnectionMasterClass.getConnection();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter emp number");		//63
		int a=sc.nextInt();
		
		
		String query="delete from emp where eno=?";
		
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setInt(1, a);
		
		
		int rows=ps.executeUpdate();
		if(rows>0)
			System.out.println(rows + "Records Deleted");
		else
			System.out.println("No Record Deleted");
		

		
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