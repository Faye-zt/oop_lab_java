package com.coursedesign.demo.a24readconfig;

import java.io.IOException;
import java.util.Properties;

public class Test {
    public static void main(String[] args) throws IOException {
        Properties properties = new Properties();
        properties.load(Test.class.getClassLoader().getResourceAsStream("config.properties"));

        String appName = properties.getProperty("app.name");
        String url = properties.getProperty("db.url");
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");

        System.out.println(appName);
        System.out.println(url);
        System.out.println(user);
        System.out.println(password);
    }
}
