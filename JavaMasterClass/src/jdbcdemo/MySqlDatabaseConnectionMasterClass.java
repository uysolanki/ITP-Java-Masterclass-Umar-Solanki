package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySqlDatabaseConnectionMasterClass {

	public static Connection getConnection() throws Exception
	{
//		Class.forName("com.mysql.jdbc.Driver");  
//		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/newtestdb", "root", "");
//		return connection;
		
		String jdbcDriver="com.mysql.jdbc.Driver";
		String username="root";
		String password="";
		String databaseUrl="jdbc:mysql://localhost:3306/";
		String databaseName="newtestdb";
		
		Class.forName(jdbcDriver);
		Connection connection = DriverManager.getConnection(databaseUrl+databaseName, username, password);
		return connection;
	}
}
