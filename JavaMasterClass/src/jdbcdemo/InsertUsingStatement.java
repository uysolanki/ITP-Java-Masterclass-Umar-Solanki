package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertUsingStatement {

	public static void main(String[] args) throws Exception
	{
		
		Class.forName("com.mysql.jdbc.Driver");  
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/newtestdb", "root", "");
	
		Statement st=connection.createStatement();
		
		String query="insert into emp values(1,'Alice',800)";
		
		int rows=st.executeUpdate(query);
		if(rows>0)
			System.out.println(rows + "Records Inserted");
		else
			System.out.println("No Record Inserted");
		

		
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