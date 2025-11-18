package com.coursedesign.demo.a30employeepayrollsystem;

public class PartTimeEmployee extends Employee{
    private double time;

    public PartTimeEmployee() {
    }

    public PartTimeEmployee(int id, String name, double baseSalary,double time) {
        super(id, name, baseSalary);

        this.time = time;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    @Override
    public double calculateSalary() {
        return time * this.getBaseSalary();
    }

}
