package com.wll.javademo;
import java.util.Scanner;
public class If_Demo4 {
    public static void main(String[] args) {
        int x, y;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入x的值：");
        x = sc.nextInt();
        if (x >= 0) {
            if (x <= 10) {
                y = x * x - 5;
            } else {
                y = x * x * x;
            }
        } else {
            y = x + 1;
        }
        System.out.println("y的值为：" + y);

        // 求三个数的最大值（代码片段补全）
        int a, b, c, max;
        System.out.println("请输入第一个数：");
        a = sc.nextInt();
        System.out.println("请输入第二个数：");
        b = sc.nextInt();
        System.out.println("请输入第三个数：");
        c = sc.nextInt();
        if (a > b) {
            if (a > c) {
                max = a;
            } else {
                max = c;
            }
        } else {
            if (b > c) {
                max = b;
            } else {
                max = c;
            }
        }
        System.out.println("最大的值是：" + max);
    }
}
