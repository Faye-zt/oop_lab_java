package com.coursedesign.demo.a30employeepayrollsystem;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class Company {
    private List<Employee> employees;

    public Company() {
        employees = new ArrayList<>();
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee){
        employees.add(employee);
    }

    public void removeEmployee(Employee employee){
        employees.remove(employee);
    }

    public double calculateTotalSalary(){
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        return totalSalary;
    }

    public void sortEmployeesBySalary(){
        Collections.sort(employees, Comparator.comparingDouble(Employee::calculateSalary));
    }

    public void displayEmployees(){
        for (Employee employee : employees) {
            employee.getEmployeeInfo();
        }
    }

    public Employee findHighestPaidEmployee() {
        return employees.stream()
                .max(Comparator.comparingDouble(Employee::calculateSalary))
                .orElse(null);
    }

    public Employee findLowestPaidEmployee() {
        return employees.stream()
                .min(Comparator.comparingDouble(Employee::calculateSalary))
                .orElse(null);
    }

    public static void main(String[] args) {
        Company company = new Company();


        SalesEmployee se1 = new SalesEmployee(1, "Sales Employee", 5000, 3000);
        SalesEmployee se2 = new SalesEmployee(2, "Sales Employee", 4000, 2000);
        PartTimeEmployee pe1 = new PartTimeEmployee(3, "Part Time Employee", 100, 10);
        FullTimeEmployee fe1 = new FullTimeEmployee(4, "Full Time Employee", 8000,5000);

        company.addEmployee(se1);
        company.addEmployee(se2);
        company.addEmployee(pe1);
        company.addEmployee(fe1);
        company.displayEmployees();

        company.removeEmployee(se2);
        company.displayEmployees();

        double totalSalary = company.calculateTotalSalary();
        System.out.println("Total Salary: " + totalSalary);

        company.sortEmployeesBySalary();
        company.displayEmployees();

        Employee highestPaidEmployee = company.findHighestPaidEmployee();
        System.out.println("Highest Paid Employee: " + highestPaidEmployee.getName());

        Employee lowestPaidEmployee = company.findLowestPaidEmployee();
        System.out.println("Lowest Paid Employee: " + lowestPaidEmployee.getName());
    }
}
