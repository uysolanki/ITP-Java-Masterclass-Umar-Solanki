package jdbcdemo;

import java.sql.Connection;
import java.sql.Statement;

public class UpdateUsingStatement {
public static void main(String[] args) throws Exception
{
	
	Connection con=MySqlDatabaseConnectionMasterClass.getConnection();
	Statement st=con.createStatement();
	String query="update emp set sal=1000 where eno=1";
	
	int rows=st.executeUpdate(query);
	if(rows>0)
		System.out.println(rows + "Records Updated");
	else
		System.out.println("No Record Updated");
	

	
	st.close();
	con.close();

}
}
