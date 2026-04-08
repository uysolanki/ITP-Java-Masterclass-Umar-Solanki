package oopsdemo;

public class CustomerApp {

	public static void main(String[] args) {
		Customer customer1=new Customer();
		customer1.setCustomerName("Alice");
		customer1.setPassword("Abc123");
		System.out.println(customer1.getCustomerName());
		System.out.println(customer1.getPassword());

	}

}
