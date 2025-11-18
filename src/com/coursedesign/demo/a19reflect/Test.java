package com.coursedesign.demo.a19reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Test {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException {
        Class clazz1 = Class.forName("com.coursedesign.demo.a19reflect.Employee");
        System.out.println("构造方法");
        Constructor[] con = clazz1.getDeclaredConstructors();
        for (Constructor c : con) {
            System.out.println(c);
        }

        System.out.println("成员变量");
        Field[] field = clazz1.getDeclaredFields();
        for (Field f : field) {
            System.out.println(f);
        }

        System.out.println("equals:");
        Method equals = clazz1.getMethod("equals", Object.class);
        System.out.println(equals);

        System.out.println("hashCode:");
        Method hashCode = clazz1.getMethod("hashCode");
        System.out.println(hashCode);

    }
}
