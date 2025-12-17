package com.wll.javademo;
import java.util.Scanner;
public class Array_Demo2 {
    public static void main(String[] args) {
        // 定义3行4列的二维数组
        int[][] a = new int[3][4];
        Scanner sc = new Scanner(System.in);
        int i, j;

        // 输入12个整数给二维数组
        System.out.println("请输入十二个整数：");
        for (i = 0; i < a.length; i++) {
            for (j = 0; j < a[i].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // 表格形式输出二维数组
        System.out.println("表格式输出数组：");
        for (i = 0; i < a.length; i++) {
            for (j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println(); // 换行实现行分隔
        }

        sc.close();
    }
}
