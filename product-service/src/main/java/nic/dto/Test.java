package nic.dto;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

	public static void main(String[] args) {
		
		
	List<Employee> employees = List.of(new Employee("A", 5000.0),
			new Employee("B", 7000.0),
			new Employee("C", 6000.0),
			new Employee("D", 8000.0));
	
	
	
	LinkedHashMap<Double,Employee> collect = employees.stream()
		.sorted( Comparator.comparing(Employee::getSalary)).
				collect(Collectors.toMap(Employee::getSalary, emp->emp,(emp1,emp2)->emp1
						,LinkedHashMap::new));
	System.out.println(collect);
	
	}
}
class Employee //implements Comparator<Double>
{
	String name;
	Double salary;
	
	public Employee(String name, Double salary) {
		this.name=name;
		this.salary=salary;
	}
	
	public String getName() {
		return name;
	}
	
	public Double getSalary() {
		return salary;
	}
	@Override
	public String toString() {	
		return "Employee [name=" + name + ", salary=" + salary + "]";
	}
//	@Override
//	public int compare(Double o1, Double o2) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
}