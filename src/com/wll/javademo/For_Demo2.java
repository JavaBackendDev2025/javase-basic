package com.wll.javademo;
import java.util.Scanner;
public class For_Demo2 {
    public static void main(String[] args) {
        int a, i, s, k;
        Scanner sc = new Scanner(System.in);
        System.out.println("输入十个整数：");

        // 循环输入10个数，仅累加正整数并统计个数
        for (s = 0, k = 0, i = 1; i <= 10; i++) {
            a = sc.nextInt();
            if (a <= 0) {
                continue; // 跳过非正整数
            }
            s = s + a;
            k++;
        }

        // 输出总和与正整数个数
        System.out.println("s=" + s + "\n" + "k=" + k);
        sc.close();
    }
}
