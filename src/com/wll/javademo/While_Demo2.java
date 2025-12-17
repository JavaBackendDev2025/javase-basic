package com.wll.javademo;
import java.util.Scanner;
public class While_Demo2 {
    public static void main(String[] args) {
        int i, n, s;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        n = sc.nextInt();

        s = 0;
        i = 1;
        while (i <= n) {
            s = s + i;
            i++;
        }
        System.out.println("和是：" + s);
        sc.close();
    }
}
