package com.coursedesign.demo.a29shapemetrics;

public class ShapeManager {
    public static void main(String[] args) {
        Shape shape = new Circle(5);
        shape.displayInfo();
        System.out.println("面积：" + shape.calculateArea());
        System.out.println("周长：" + shape.calculatePerimeter());
        System.out.println("形状：" + shape.getShapeName());

        shape = new Rectangle(5, 10);
        shape.displayInfo();
        System.out.println("面积：" + shape.calculateArea());
        System.out.println("周长：" + shape.calculatePerimeter());
        System.out.println("形状：" + shape.getShapeName());

        shape = new Triangle(3, 4, 5);
        shape.displayInfo();
        System.out.println("面积：" + shape.calculateArea());
        System.out.println("周长：" + shape.calculatePerimeter());
        System.out.println("形状：" + shape.getShapeName());
    }
}
