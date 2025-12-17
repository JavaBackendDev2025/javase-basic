package com.wll.javademo;
import java.util.Scanner;
public class
Switch_Demo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的月度积分(0-1000分)：");
        int score = sc.nextInt();

        if (score < 0 || score > 1000) {
            System.out.println("积分不合法");
        } else {
            String level;
            int key = score / 200;

            switch (key) {
                case 5:
                case 4:
                    level = "钻石";
                    break;
                case 3:
                    level = "白金";
                    break;
                case 2:
                    level = "黄金";
                    break;
                case 1:
                    level = "白银";
                    break;
                default:
                    level = "普通";
                    break;
            }
            System.out.println("你的会员等级为：" + level + "会员");
        }
        sc.close();
    }
}
