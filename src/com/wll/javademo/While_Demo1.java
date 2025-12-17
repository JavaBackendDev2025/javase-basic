package com.wll.javademo;
import java.util.Scanner;
public class While_Demo1 {
    public static void main(String[] args) {
        int m, c;
        float d = 0, f;
        Scanner sc = new Scanner(System.in);

        // 输入合法性校验：确保输入的是正整数
        while (true) {
            System.out.println("请输入购货金额：");
            if (sc.hasNextInt()) {
                m = sc.nextInt();
                if (m >= 0) {
                    break; // 输入合法，退出循环
                } else {
                    System.out.println("购货金额不能为负数，请重新输入！");
                }
            } else {
                System.out.println("输入格式错误，请输入有效的正整数！");
                sc.next(); // 清除非法输入
            }
        }

        // 确定折扣档位
        if (m >= 2000) {
            c = 8;
        } else {
            c = m / 250;
        }

        // 根据档位匹配折扣率
        switch (c) {
            case 0:
                d = 0;
                break;
            case 1:
                d = 5;
                break;
            case 2:
            case 3:
                d = 7.5f;
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                d = 10;
                break;
            case 8:
                d = 10;
                break;
        }

        // 计算实付金额并输出
        f = m * (1 - d / 100);
        System.out.println("实付金额是：" + f);

        sc.close();
    }
}
