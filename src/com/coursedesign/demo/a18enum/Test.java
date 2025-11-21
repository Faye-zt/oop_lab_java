package com.coursedesign.demo.a18enum;

public class Test {
    public static void main(String[] args) {
        UserRole role = UserRole.ADMIN;
        System.out.println("role.name = " + role.name());
        System.out.println("role.permission = "+role.getPermission());

        System.out.println("------------");

        UserRole[] roles = UserRole.values();
        for (UserRole userRole : roles) {
            System.out.println(userRole.name() + " : " + userRole.getPermission());
        }
    }
}
