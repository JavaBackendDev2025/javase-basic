package com.wll.javademo;
import java.util.LinkedList;
public class LinkedList_Demo {
    public static void main(String[] args) {
        // 创建LinkedList集合
        LinkedList<String> linkedList = new LinkedList<>();
        System.out.println("初始化LinkedList：" + linkedList);

        // 从尾部添加元素
        linkedList.add("日月");
        linkedList.add("星辰");
        System.out.println("尾部添加元素后：" + linkedList);
        System.out.println("LinkedList元素个数：" + linkedList.size());

        // 获取指定位置的元素（索引1）
        System.out.println("索引1的元素：" + linkedList.get(1));

        // 在指定位置插入元素（索引1插入"满天星"）
        linkedList.add(1, "满天星");
        System.out.println("索引1插入'满天星'后：" + linkedList);

        // 替换指定位置的元素（索引1替换为"腊梅"）
        linkedList.set(1, "腊梅");
        System.out.println("索引1替换为'腊梅'后：" + linkedList);

        // 从头部添加元素
        linkedList.addFirst("开头");
        System.out.println("头部添加'开头'后：" + linkedList);

        // 从尾部添加元素
        linkedList.addLast("结尾");
        System.out.println("尾部添加'结尾'后：" + linkedList);
    }
}
