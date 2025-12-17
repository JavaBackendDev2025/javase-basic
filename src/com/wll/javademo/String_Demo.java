package com.wll.javademo;

public class String_Demo {
    public static void main(String[] args) {
        // 1. 演示字符串长度方法length()
        String str = "你好，魏泷泷！";
        System.out.println("字符串长度：" + str.length());

        // 2. 演示字符串相等比较：equals()和equalsIgnoreCase()
        String str1 = "Java";
        boolean b1 = str1.equals("java");
        boolean b2 = str1.equalsIgnoreCase("java");
        boolean b3 = "java".equals("java");

        System.out.println("Java和java是否相等(equals)：" + b1);
        System.out.println("大小写不敏感时Java和java是否相等(equalsIgnoreCase)：" + b2);
        System.out.println("java和java是否相等：" + b3);

        // 3. 演示字符串大小比较：compareTo()和compareToIgnoreCase()
        String s1 = "123a"; // a的ASCII码是97
        String s2 = "123A"; // A的ASCII码是65
        String s3 = "123B"; // B的ASCII码是66

        int result1 = s1.compareTo(s2);
        int result2 = s1.compareToIgnoreCase(s3);

        System.out.println("s1跟s2比较(compareTo)：" + result1);
        System.out.println("忽略大小写比较s1跟s3(compareToIgnoreCase)：" + result2);

        // 4. 演示StringBuffer的比较方式
        StringBuffer buffer1 = new StringBuffer("Java");
        StringBuffer buffer2 = new StringBuffer("Java");

        // StringBuffer需转成String后再用equals比较内容
        boolean b4 = buffer1.toString().equals(buffer2.toString());
        System.out.println("StringBuffer内容比较结果：" + b4);
    }
}
