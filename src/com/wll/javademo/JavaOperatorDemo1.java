package com.wll.javademo;

public class JavaOperatorDemo1 {
    public static void main(String[] args) {
        int a=10;
        int b=20;
        int c=30;
        System.out.println("a+b="+(a+b));
        System.out.println("a-b="+(a-b));
        System.out.println("a*b="+(a*b));
        System.out.println("a/b="+(a/b));
        System.out.println("a%b="+(a%b));
        System.out.println("a++="+(a++));
        System.out.println("++a="+(++a));
        System.out.println("b--="+(b--));
        System.out.println("--b="+(--b));

        int j=5;
        int k=5;
        int l=2*++j;
        int m=2*k++;
        System.out.println("j="+j+",l="+l);
        System.out.println("k="+j+",m="+m);

        int A=10;
        int B=20;
        System.out.println("A==B="+(A==B));
        System.out.println("A!=B="+(A!=B));
        System.out.println("A>B="+(A>B));
        System.out.println("A>=B="+(A>=B));
        System.out.println("A<=B="+(A<=B));
        System.out.println("A<B="+(A<B));

        c = a & b;
        System.out.println("a&b=" + c);

        c = a | b;
        System.out.println("a|b=" + c);

        c = a ^ b;
        System.out.println("a^b=" + c);

        c = ~a;
        System.out.println("~a=" + c);

        c = a << 2;
        System.out.println("a<<2=" + c);

        c = a >> 2;
        System.out.println("a>>2=" + c);

        c = a >>> 2;
        System.out.println("a>>>2=" + c);



    }
}
