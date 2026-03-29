package org.zxy;

public class TestData {

    public static void main11(String[] args) {
        

    }



    public static void main2(String[] args) {
        Integer i = 100;
        int a = i;
        System.out.println(a);

        int a2 = i.intValue();
        System.out.println(a2);
    }


    public static void main1(String[] args) {
        int a = 10;
        Integer i = a;
        System.out.println(i);

        Integer i1 = Integer.valueOf(a);
        System.out.println(i1);
    }
}
