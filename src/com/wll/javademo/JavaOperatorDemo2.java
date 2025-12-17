package com.wll.javademo;

public class JavaOperatorDemo2 {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;

        System.out.println("a&b=" + (a & b));
        System.out.println("a|b=" + (a | b));
        System.out.println("!(a&b)=" + !(a & b));
        System.out.println("!(a|b)=" + !(a | b));

        int d = 5;
        boolean e = (d < 4) && (d++ < 10);
        System.out.println(e);
        System.out.println(d);

        int z = 10;
        int x = 20;
        int v = 0;

        v = z + x;
        System.out.println(v);
        v += z;
        System.out.println(v);
        v -= z;
        System.out.println(v);
        v *= z;
        System.out.println(v);
        v /= z;
        System.out.println(v);

        int m = 13;
        v %= m;
        System.out.println(v);

        int l, s;
        l = 10;
        s = (l == 1) ? 20 : 30;
        System.out.println(s);
    }
}
