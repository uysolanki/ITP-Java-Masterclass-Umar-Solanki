package jdbcdemo;

import java.sql.Connection;
import java.sql.Statement;

public class DeleteUsingStatement {
public static void main(String[] args) throws Exception
{
	
	Connection con=MySqlDatabaseConnectionMasterClass.getConnection();
	Statement st=con.createStatement();
	String query="delete from emp where eno=6";
	
	int rows=st.executeUpdate(query);
	if(rows>0)
		System.out.println(rows + "Records Deleted");
	else
		System.out.println("No Record Deleted");
	

	
	st.close();
	con.close();

}
}
