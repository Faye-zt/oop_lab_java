package com.coursedesign.demo.a11fileio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) throws IOException {
        String filePath = "src\\com\\coursedesign\\demo\\a11fileio\\user.txt";
        FileOutputStream stream1 = new FileOutputStream(filePath);

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入内容");

        String input = sc.nextLine();
        stream1.write(input.getBytes());
        stream1.close();

        StringBuilder sb = new StringBuilder();
        FileInputStream stream2 = new FileInputStream(filePath);
        int ch;
        while((ch = stream2.read()) != -1){
            sb.append((char)ch);
        }

        System.out.println( sb);

    }
}
