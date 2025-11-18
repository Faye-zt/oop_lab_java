package com.coursedesign.demo.a29shapemetrics;

public class Rectangle implements Shape{
    private double length;
    private double width;

    public Rectangle() {
    }

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    //面积
    @Override
    public double calculateArea() {
        return length * width;
    }

    //周长
    @Override
    public double calculatePerimeter() {
        return (length + width) * 2;
    }

    //形状
    @Override
    public String getShapeName() {
        return "矩形";
    }

    //显示信息
    @Override
    public void displayInfo() {
        System.out.println("这是一个长为" + length + "，宽为" + width + "的" + getShapeName());
    }
}
