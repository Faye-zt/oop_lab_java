package com.coursedesign.demo.a30employeepayrollsystem;

import java.util.Objects;

public abstract class Employee {
    private int id;
    private String name;
    private double baseSalary;

    public Employee() {
    }

    public Employee(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public abstract double calculateSalary();

    public String getEmployeeInfo(){
        return "员工编号：" + id + "\n员工姓名：" + name + "\n员工基本工资：" + baseSalary;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return id == employee.id &&
                Objects.equals(name, employee.name) &&
                Double.compare(employee.baseSalary, baseSalary) == 0;
    }

    public int hashCode(){
        return Objects.hash(id, name, baseSalary);
    }
}
