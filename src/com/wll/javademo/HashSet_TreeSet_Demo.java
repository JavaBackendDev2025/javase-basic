package com.wll.javademo;
import java.util.HashSet;
import java.util.TreeSet;
public class HashSet_TreeSet_Demo {
    public static void main(String[] args) {
        // ========== HashSet 演示 ==========
        // 创建HashSet集合
        HashSet<String> hashSet = new HashSet<>();
        System.out.println("初始化HashSet：" + hashSet);

        // 添加元素（自动去重）
        hashSet.add("日月");
        hashSet.add("星辰");
        hashSet.add("日月");
        System.out.println("添加元素后HashSet：" + hashSet);
        System.out.println("HashSet元素个数：" + hashSet.size());

        // 判断元素是否存在
        System.out.println("HashSet包含'日月'：" + hashSet.contains("日月"));

        // 删除元素
        hashSet.remove("日月");
        System.out.println("删除'日月'后HashSet：" + hashSet);

        // 清空元素
        hashSet.clear();
        System.out.println("清空后HashSet：" + hashSet);
        System.out.println("====================================");

        // ========== TreeSet 演示 ==========
        // 创建TreeSet集合
        TreeSet<String> treeSet = new TreeSet<>();
        System.out.println("初始化TreeSet：" + treeSet);

        // 添加元素（自动去重+自然排序）
        treeSet.add("日月");
        treeSet.add("星辰");
        treeSet.add("满天星");
        treeSet.add("日月");
        System.out.println("添加元素后TreeSet：" + treeSet);
        System.out.println("TreeSet元素个数：" + treeSet.size());

        // 获取首尾元素
        System.out.println("TreeSet第一个元素：" + treeSet.first());
        System.out.println("TreeSet最后一个元素：" + treeSet.last());

        // 删除元素
        treeSet.remove("满天星");
        System.out.println("删除'满天星'后TreeSet：" + treeSet);
    }
}
