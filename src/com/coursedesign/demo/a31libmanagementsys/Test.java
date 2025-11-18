package com.coursedesign.demo.a31libmanagementsys;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Test {
    private static final ArrayList<Book> books = new ArrayList<>();

    public static void addBook(Book book){
        books.add(book);
    }

    public static void checkAllBooks(ArrayList<Book>  books){
        books.sort(Comparator.comparing(Book::getIsbn));

        if(books.isEmpty()){
            System.out.println("暂无数据");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    public static void lendBook(String isbn) {
        boolean found = false;
        for (Book book : books) {
            if(book.getIsbn().equals(isbn)){
                found = true;
                if(book.getInventory() > 0){
                    book.setInventory(book.getInventory() - 1);
                    System.out.println("借书成功！");
                }else{
                    System.out.println("库存不足！");
                }
            }
        }
        if(!found){
            System.out.println("未找到该书！");
        }
    }

    public static void returnBook(String isbn) {
        boolean found = false;
        for (Book book : books) {
            if(book.getIsbn().equals(isbn)){
                found = true;
                book.setInventory(book.getInventory() + 1);
                System.out.println("还书成功！");
            }
        }
        if (!found){
            System.out.println("未找到该书！");
        }
    }

    public static void saveBooksToFile(String filename){
        try(BufferedWriter writer = Files.newBufferedWriter(Paths.get(filename))){
            for (Book book : books) {
                String line = String.format("%s,%s,%s,%d",
                        book.getIsbn(),
                        book.getName(),
                        book.getAuthor(),
                        book.getInventory());
                writer.write(line);
                writer.newLine();
            }
        }catch (IOException e){
            System.out.println("保存文件失败：" + e.getMessage());
        }
    }

    public static void loadBooksFromFile(String filename){
        books.clear();
        try(BufferedReader reader = Files.newBufferedReader(Paths.get(filename))){
            String line;
            while((line = reader.readLine()) != null){
                line = line.trim();
                if(line.isEmpty()) continue;

                String[] parts = line.split(",", -1);
                if(parts.length != 4){
                    System.out.println("无效的行：" + line);
                    continue;
                }

                String isbn = parts[0];
                String name = parts[1];
                String author = parts[2];
                int inventory = Integer.parseInt(parts[3]);

                books.add(new Book(isbn, name, author, inventory));
            }
            System.out.println("已加载" + books.size() + "本书");
        } catch (IOException e) {
            System.out.println("文件不存在或读取失败，将使用空书库");
        }
    }

    public static void main(String[] args) {
        String filename = "books.txt";

        loadBooksFromFile(filename);

        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.println("\n===欢迎使用图书管理系统===");
            System.out.println("请选择操作：");
            System.out.println("1. 添加图书");
            System.out.println("2. 查看所有图书");
            System.out.println("3. 借书");
            System.out.println("4. 还书");
            System.out.println("5. 保存图书");
            System.out.println("6. 退出");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("请输入ISBN");
                    String isbn = scanner.nextLine().trim();
                    System.out.print("请输入书名");
                    String name = scanner.nextLine().trim();
                    System.out.print("请输入作者");
                    String author = scanner.nextLine().trim();
                    System.out.print("请输入库存");
                    int inventory = scanner.nextInt();

                    if (inventory < 0){
                        System.out.println("库存不能小于0");
                    }else{
                        addBook(new Book(isbn, name, author, inventory));
                        System.out.println("添加成功!");
                    }
                    break;

                case 2:
                    checkAllBooks(books);
                    break;

                case 3:
                    System.out.print("请输入要借书的ISBN");
                    lendBook(scanner.nextLine());
                    break;

                case 4:
                    System.out.print("请输入要还书的ISBN");
                    returnBook(scanner.nextLine());
                    break;

                case 5:
                    saveBooksToFile(filename);
                    break;

                case 6:
                    System.out.println("感谢使用图书管理系统！");
                    return;

                default:
                    System.out.println("无效的选择，请重新输入！");

            }
        }
    }
}
