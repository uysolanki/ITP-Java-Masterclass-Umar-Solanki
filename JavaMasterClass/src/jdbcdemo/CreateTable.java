package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {

	public static void main(String[] args) throws Exception
	{
		
		Class.forName("com.mysql.jdbc.Driver");    //older version

		//Class.forName("com.mysql.cj.jdbc.Driver"); //new version  8.0.33

		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/newtestdb", "root", "");
	
		Statement st=connection.createStatement();
		
		String query="create table emp(\r\n"
				+ "eno int(5) primary key,\r\n"
				+ "ename varchar(10),\r\n"
				+ "sal int(5))";
		
		st.execute(query);
		
		System.out.println("Table created");
		
		st.close();
		connection.close();
		
	
	}

}


/*
create table emp(
eno int(5) primary key,
ename varchar(10),
sal int(5));
*/