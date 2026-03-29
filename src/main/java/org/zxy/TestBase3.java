package org.zxy;

import java.util.Arrays;

public class TestBase3 {

    public static String myToString(int[] array){
        String ret = "[";

        for (int i = 0; i < array.length; i++) {
            ret += array[i];
            if (i != array.length - 1) {
                ret += ",";
            }
        }
        ret += "]";
        return ret;
    }

    public static void main12(String[] args) {
        int[] array = {1,2,3,4,5};

        String ret = myToString(array);
        System.out.println(ret);
    }
    //返回结果：[1,2,3,4,5]

    public static int[] func(){
        int[] ret = {1,2,3,4};
        return ret;
    }

    public static void main2(String[] args) {
        int[] r = func();
        System.out.println(Arrays.toString(r));
    }

    public static void test1(int[] array){
        array = new int[]{10,20,30,40,50};
    }

    public static void test2(int[] array){
        array[0] = 99;
    }

    public static void main1(String[] args) {
        int[] array = {1,2,3,4,5};
        test1(array);
        //test2(array);
        System.out.println(Arrays.toString(array));
    }
}
