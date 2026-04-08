package java8features;

import java.util.List;

public class DriverApp {

	public static void main(String[] args) {
		List<Employee> employeesList=EmployeeRepository.getEmployeeList();
		System.out.println(employeesList);

	}

}
