package jdbcdemo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class SelectUsingStatement {

	public static void main(String[] args) throws Exception
	{
		Connection con=MySqlDatabaseConnectionMasterClass.getConnection();
		Statement st=con.createStatement();
		
		String query="select ename,sal from emp where eno=3";
		
		ResultSet rs=st.executeQuery(query);
		
		if(rs.next())
		{
			System.out.println(rs.getString(1) + "  "+rs.getInt(2));
		}

		rs.close();
		st.close();
		con.close();
	}

}
