package com.oop.demo.a32bankaccountmanager;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bank {
    private static final String DATA_FILE = "accounts.dat";
    private Map<Integer,Account> accounts = new HashMap<>();

    //load
    public void loadAccounts() throws ClassNotFoundException {
        File file = new File(DATA_FILE);
        if(!file.exists()){
            System.out.println("未找到账户数据文件，将创建新系统。");
            return;
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            accounts = (Map<Integer, Account>) ois.readObject();
            System.out.println("数据加载成功。");
        } catch (IOException e) {
            System.out.println("数据加载失败。" + e.getMessage());
            accounts = new HashMap<>();
        }
    }

    //save
    public void saveAccounts() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE));
        try {
            oos.writeObject(accounts);
            System.out.println("数据已保存。");
        } catch (IOException e) {
            System.out.println("数据保存失败。" + e.getMessage());
            throw e;
        }
    }

    //create
    public synchronized boolean create(int id, String name, double initBalance) throws IOException {
        if (accounts.containsKey(id)){
            return false;
        }
        accounts.put(id, new Account(id, name, initBalance));
        saveAccounts();
        return true;
    }

    //deposit
    public synchronized boolean deposit(int id, double amount) throws IOException {
        Account account = accounts.get(id);
        if(account == null) return false;
        account.deposit(amount);
        saveAccounts();
        return true;
    }

    //withdraw
    public synchronized boolean withdraw(int id, double amount) throws IOException {
        Account account = accounts.get(id);
        if(account == null) return false;
        if (amount <= 0) return false;
        if (!account.withdraw(amount)) return false;
        saveAccounts();
        return true;
    }

    //display
    public synchronized void displayAllAccounts(){
        if(accounts.isEmpty()){
            System.out.println("No accounts.");
        }else {
            accounts.values().forEach(System.out::println);

        }
    }

    //test
    public static void main(String[] args) throws ClassNotFoundException, IOException {
        Bank bank = new Bank();
        bank.loadAccounts();

        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("\n===银行账户管理系统===");
            System.out.println("1. 创建账户");
            System.out.println("2. 存款");
            System.out.println("3. 取款");
            System.out.println("4. 查询余额");
            System.out.println("5. 显示所有账户");
            System.out.println("6. 退出");
            System.out.println("请选择操作");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("请输入账户ID：");
                    int id = sc.nextInt();
                    System.out.println("请输入账户名称：");
                    String name = sc.next();
                    System.out.println("请输入初始金额：");
                    double initBalance = sc.nextDouble();
                    if(bank.create(id, name, initBalance)){
                        System.out.println("账户创建成功.");
                    }else {
                        System.out.println("账户已存在.");
                    }
                    break;

                case 2:
                    System.out.println("请输入账户ID：");
                    int depid = sc.nextInt();
                    System.out.println("请输入存款金额：");
                    double depamount = sc.nextDouble();
                    if(bank.deposit(depid, depamount)){
                        System.out.println("存款成功.");
                    }else {
                        System.out.println("账户不存在.");
                    }
                    break;

                case 3:
                    System.out.println("请输入账户ID：");
                    int witid = sc.nextInt();
                    System.out.println("请输入取款金额：");
                    double witamount = sc.nextDouble();
                    if(bank.withdraw(witid, witamount)){
                        System.out.println("取款成功.");
                    }else {
                        System.out.println("账户不存在或余额不足");
                    }

                    break;

                case 4:
                    System.out.println("请输入账户ID：");
                    int balid = sc.nextInt();
                    Account account = bank.accounts.get(balid);
                    if(account != null){
                        System.out.println("账户余额为：" + account.getBalance());
                    }else {
                        System.out.println("账户不存在.");
                    }
                    break;

                case 5:
                    bank.displayAllAccounts();
                    break;


                case 6:
                    bank.saveAccounts();
                    System.out.println("已退出.");
                    return;

                default:
                    System.out.println("无效的选择.");

            }
        }
    }
}
