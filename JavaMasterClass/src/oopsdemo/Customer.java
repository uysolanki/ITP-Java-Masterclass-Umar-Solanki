package oopsdemo;

public class Customer {

		private String customerName;
		private String password;
		private double balance;
		public int regNo;
		
		public void setCustomerName(String cust)		//write
		{
			customerName=cust;
		}
		
		public String getCustomerName()					//read
		{
			return customerName;
		}
		
		public void setPassword(String pass)		//write
		{
			password=pass;
		}
		
		public String getPassword()					//read
		{
			return password;
		}
		
		
}


