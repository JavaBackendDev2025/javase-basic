package com.wll.javademo;

import java.util.Scanner;

public class If_Demo3 {
    public static void main(String[] args) {
        // 单if判断最大值
        int a, b, max;
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入第一个值：");
        a = sc.nextInt();
        System.out.println("请输入第二个值：");
        b = sc.nextInt();
        max = a;
        if (b > max) {
            max = b;
        }
        System.out.println("最大值是：" + max);

        // if-else判断最大值
        System.out.println("=====if-else版本=====");
        System.out.println("请输入第一个值：");
        a = sc.nextInt();
        System.out.println("请输入第二个值：");
        b = sc.nextInt();
        if (a > b) {
            max = a;
        } else {
            max = b;
        }
        System.out.println("最大值是：" + max);
    }

}
