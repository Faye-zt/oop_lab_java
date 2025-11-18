package com.coursedesign.demo.a29shapemetrics;

public class Circle implements Shape{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    //面积
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    //周长
    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    //形状
    @Override
    public String getShapeName() {
        return "圆";
    }

    //显示信息
    @Override
    public void displayInfo() {
        System.out.println("这是一个半径为" + radius + "的" + getShapeName());
    }
}
