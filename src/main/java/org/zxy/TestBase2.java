package org.zxy;

import java.lang.reflect.Array;
import java.util.Arrays;

public class TestBase2 {

    public static void main12(String[] args) {

    }


    public static void main5(String[] args) {


//        int[] array = {1,2,3,4,5};
//
//        System.out.println(array[0]);
//        System.out.println(array[4]);
//
//        array[0] = 100;
//        System.out.println(array[0]);


        int[] array = new int[]{10, 20, 30, 40, 50};
        for(int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }

        //把数组以字符串的形式进行输出
        String ret = Arrays.toString(array);
        System.out.println(ret);

    }

    public static void main4(String[] args) {
        int[] array = {1,2,3,4,5};

        int[] array1 = new int[]{1,2,3,4,5};

        int[] array2 = new int[5];
    }


    public static void fub (int x){
        System.out.println(x);
    }

    public static void main3(String[] args) {
        int a = 10;
        System.out.println(a);

        fub(a);
    }

    public static void main2(String[] args) {
        System.out.println(fib(1));
        System.out.println(fib(2));
        System.out.println(fib(3));
        System.out.println(fib(4));
    }

    public static int fib(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }
//
//    public static int ret (int n) {
//        if (n == 1){
//            return 1;
//        }
//        return n + ret(n-1);
//    }
//
//    public static int fun (int n){
//        if (n<10){
//            return n;
//        }
//        return n % 10 + fun(n/10);
//    }

    public static void print1(int n) {
        if (n < 10) {
            System.out.println(n);
        } else {
            print1(n / 10);
            System.out.println(n % 10);
        }
    }

    public static void main1(String[] args) {
        print1(123);
    }
}
