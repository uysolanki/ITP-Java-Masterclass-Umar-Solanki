package pack1;

import java.time.LocalDate;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		List<Employee> employees=EmployeeRepository.getEmployeeList();
//		System.out.println(employees);
//		
//		List<String> employees1=employees.stream().map(employee->employee.getName()).collect(Collectors.toList());
//		System.out.println(employees1);
//		
//		employees.stream().map(employee->employee.getName()).forEach(System.out::println);
//		
//		List<String> employees2=employees
//				.stream()
//				.filter(employee->"IT".equalsIgnoreCase(employee.getDepartment()))
//				.map(emp->emp.getName())
//				.collect(Collectors.toList());
//		
//		double s=employees
//				.stream()
//				.filter(employee->"IT".equalsIgnoreCase(employee.getDepartment()))
//				.mapToDouble(Employee::getSalary)
//				.sum();
//		
//		
//		System.out.println(s);
//		List<String> months=new ArrayList(Arrays.asList("January","February","March","April","May","June","July","August","September","October","November","December"));
//
//		
//		String combined = months.stream().reduce("", (a, b) -> a + " " + b);
//		System.out.println(combined);
//
//		List<Integer> numbers = new ArrayList(Arrays.asList(1,12,3,4,5));
//
//		int max = numbers.stream()
//		        .reduce(Integer::max)
//		        .orElse(0);
//		System.out.println(max);
//		
//		List<Integer> numbers = new ArrayList(Arrays.asList(1,12,3,4,5));
//
//		int sum=	numbers.stream().reduce(0,(acc,num) -> acc + num);
//		System.out.println(sum);
		
		
		LocalDate date = LocalDate.now();
		System.out.println(date); 
	}

}
