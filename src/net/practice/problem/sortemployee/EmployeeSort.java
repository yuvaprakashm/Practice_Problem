package net.practice.problem.sortemployee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EmployeeSort {

	public static void main(String[] args) {

		List<Employee> employees = new ArrayList<>();

		employees.add(new Employee(1, "John", 50000));
		employees.add(new Employee(2, "David", 70000));
		employees.add(new Employee(3, "Smith", 40000));
		
		//Using Comparator
		// Sort by salary ascending
		Collections.sort(employees, new Comparator<Employee>() {

			@Override
			public int compare(Employee e1, Employee e2) {

				return Double.compare(e1.salary, e2.salary);
			}
		});

		System.out.println(employees);
		
		//Using Lambda Expression
		Collections.sort(employees,
                (e1, e2) -> Double.compare(e1.salary, e2.salary));

        employees.forEach(System.out::println);
	}
}

class Employee {

	int id;
	String name;
	double salary;

	Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return id + " " + name + " " + salary;
	}
}

