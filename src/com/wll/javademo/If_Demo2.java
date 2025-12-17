package com.wll.javademo;

import java.util.Scanner;

public class If_Demo2 {
    public static void main(String[] args) {
        int score;
        String level;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入score的值：");
        score = sc.nextInt();
        if (score >= 90) {
            level = "优秀";
        } else if (score >= 60) {
            level = "及格";
        } else {
            level = "不及格";
        }
        System.out.println("分数：" + score + "等级：" + level);
    }
}
