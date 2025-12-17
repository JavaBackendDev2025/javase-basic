package com.wll.javademo;

import java.util.Scanner;

public class If_Demo1 {
    public static void main(String[] args) {
        int x, y;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入x的值：");
        x = sc.nextInt();
        if (x < 0) {
            y = x + 1;
        } else if (x < 10) {
            y = x * x - 5;
        } else {
            y = x * x;
        }
        System.out.println("y的值为：" + y);
    }
}
