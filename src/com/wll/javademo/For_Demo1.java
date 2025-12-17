package com.wll.javademo;
import java.util.Scanner;
public class For_Demo1 {
    public static void main(String[] args) {
        // 1. for循环计算1到n的和（简化版for）
        int i, n, s;
        Scanner sc = new Scanner(System.in);
        System.out.println("输入一个整数：");
        n = sc.nextInt();
        s = 0;
        i = 1;
        for (; i <= n; i++)
            s = s + i;
        System.out.println("和是：" + s);

        // 2. for循环计算 1/(1*2)+1/(2*3)+...+1/(20*21) 的和
        double t = 1, sum;
        for (sum = 0, i = 1; i <= 20; i++) {
            t = 1.0 / (i * (i + 1));
            sum += t;
        }
        System.out.println("分式和是：" + sum);

        // 3. 判断素数
        System.out.println("请输入一个整数判断是否为素数：");
        int a = sc.nextInt();
        for (i = 2; i <= a - 1; i++) {
            if (a % i == 0)
                break;
        }
        if (i == a)
            System.out.println(a + "是素数");
        else
            System.out.println(a + "不是素数");

        sc.close();
    }
}
