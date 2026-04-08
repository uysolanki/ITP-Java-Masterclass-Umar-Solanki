package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertUsingBatch {

	public static void main(String[] args) throws Exception
	{
		
		
		Connection connection = MySqlDatabaseConnectionMasterClass.getConnection();
	
		Statement st=connection.createStatement();
		
		String query1="insert into emp values(3,'Chris',800)";
		String query2="insert into emp values(4,'David',900)";
		String query3="insert into emp values(5,'Elcid',1000)";
		String query4="insert into emp values(6,'Frank',1100)";
		String query5="insert into emp values(7,'George',1200)";
		
		st.addBatch(query1);
		st.addBatch(query2);
		st.addBatch(query3);
		st.addBatch(query4);
		st.addBatch(query5);
		
		int rows[]=st.executeBatch();
		if(rows.length>0)
			System.out.println(rows.length + " Records Inserted");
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