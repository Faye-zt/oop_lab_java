package com.coursedesign.demo.a30employeepayrollsystem;

public class FullTimeEmployee extends Employee{
    private double bonus;

    public FullTimeEmployee() {
    }

    public FullTimeEmployee(int id, String name, double baseSalary,double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }


    @Override
    public double calculateSalary() {
        return this.getBaseSalary() + this.bonus;
    }

}
