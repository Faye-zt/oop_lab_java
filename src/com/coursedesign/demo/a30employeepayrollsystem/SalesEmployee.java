package com.coursedesign.demo.a30employeepayrollsystem;

public class SalesEmployee extends Employee{
    private double sales;

    public SalesEmployee() {
    }

    public SalesEmployee(int id, String name, double baseSalary,double sales) {
        super(id, name, baseSalary);
        this.sales = sales;
    }

    public double getSales() {
        return sales;
    }

    public void setSales(double sales) {
        this.sales = sales;
    }

    @Override
    public double calculateSalary() {
        return this.getBaseSalary() + this.sales * 0.05;
    }

}
