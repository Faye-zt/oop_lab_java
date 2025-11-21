package com.coursedesign.demo.a18enum;

public enum UserRole {
    ADMIN("拥有全部权限"),
    USER("拥有查看和编辑个人资料权限"),
    GUEST("仅拥有查看权限");

    private String permission;

    UserRole(String permission){
        this.permission = permission;
    }

    public String getPermission(){
        return permission;
    }
}
