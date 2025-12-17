package com.wll.javademo;
import java.util.Scanner;

public class Array_Demo1 {
    public static void main(String[] args) {
            // 定义长度为7的一维数组
            int[] a = new int[7];
            int i, temp;
            Scanner sc = new Scanner(System.in);

            // 输入数组元素
            for (i = 0; i < a.length; i++) {
                a[i] = sc.nextInt();
            }

            // 输出交换前的数组
            System.out.println("交换前：");
            for (i = 0; i < a.length; i++) {
                System.out.print(a[i] + "\t");
            }
            System.out.println();

            // 数组反转逻辑
            for (i = 0; i < a.length / 2; i++) {
                temp = a[i];
                a[i] = a[a.length - i - 1];
                a[a.length - i - 1] = temp;
            }

            // 输出交换后的数组
            System.out.println("交换后：");
            for (i = 0; i < a.length; i++) {
                System.out.print(a[i] + "\t");
            }

            sc.close();
    }
}
