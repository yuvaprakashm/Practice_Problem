package net.practice.problem.sortemployee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeSortComparable {

    public static void main(String[] args) {

        List<EmployeeData> employees = new ArrayList<>();

        employees.add(new EmployeeData(1, "John", 50000));
        employees.add(new EmployeeData(2, "David", 70000));
        employees.add(new EmployeeData(3, "Smith", 40000));

        Collections.sort(employees);

        employees.forEach(System.out::println);
    }
}

class EmployeeData implements Comparable<EmployeeData> {

    int id;
    String name;
    double salary;

    EmployeeData(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(EmployeeData e) {
        return Double.compare(this.salary, e.salary);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary;
    }
}
