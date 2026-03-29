package org.zxy;

/**
 * Hello world!
 *
 */

public class TestBase1
{
    public static void main28(String[] args) {
        while (true) {
            System.out.println("nihao");
        }
    }

    public static void main27(String[] args) {
        System.out.println(fac1(5));
        System.out.println(facSum1(5));
    }

    public  static int facSum1 (int n){
        int sum=0;
        for(int j=1;j<=n;j++){
            sum+=fac(j);
        }
        return sum;
    }

    public static int fac1 (int n){
        int ret = 1;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                ret = ret * i;
            }
        }
        return ret;
    }



    public static void main26(String[] args) {
        System.out.println(sum(2, 3));
        System.out.println(sum(1, 2, 3));
        System.out.println(sum(1.5, 2.5));
    }

    public static int sum (int a,int b) {
        return a+b;
    }

    public static int sum(int a,int b,int c) {
        return a+b+c;
    }

    public static double sum(double a,double b){
        return a+b;
    }

    public static void main25(String[] args) {
        System.out.println("n的阶数为"+fac(5));
        System.out.println("n的阶数之和为"+facSum(5));
    }

    public static int facSum (int n){
        int sum = 0;
        for (int j = 1; j <= n; j++) {
            sum += fac(j);
        }
        return sum;
    }

    public static int fac (int n) {
        int ret = 1;
        for (int i = 1; i <= n; i++) {
           ret *= i;
        }
        return ret;
    }


    public static boolean isrunnian (int year){
        if (year%400==0 || (year%4==0 && year%100!=0)){
            return true;
        }else {
            return false;
        }
    }

//    public static int sum(int a, int b) {
//        return a + b;
//    }

    public static void main24(String[] args) {
        int ret = sum(1,2);
        System.out.println(ret);

        boolean flg = isrunnian(2026);
        System.out.println(flg);
    }


    public static void main23(String[] args) {
        for (int i = 0; i < 999999; i++) {
            //求当前数字i是一个几位数
            int count = 0;
            //假设i = 123
            int tmp = i;
            while (tmp != 0){
                count++;
                tmp /= 10;
            }
            //tmp = 0    count = 3
            tmp = i;  //123
            int sum = 0;
            while (tmp != 0){
                sum += Math.pow(tmp % 10, count);
                tmp /= 10;
            }
            if (sum == i) {
                System.out.println(count+" 位的次幂数为："+i);
            }
        }
    }

    public static void main22(String[] args) {
        int n = 9;
        int i = 2;
        for (; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                System.out.println("不是素数");
                break;
            }
        }
        if (i > Math.sqrt(n)) {
            System.out.println("是素数");
        }
    }


    public static void main21(String[] args) {
        int n = 9;
        int i = 2;
        for (; i <= n - 1; i++) {
            if (n % i == 0) {
                System.out.println("不是素数");
                break;
            }
        }
        if (i > n - 1) {
            System.out.println("是素数");
        }
    }



    public static void main20(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            int ret = 1;
            for (int j = 1; j <= i; j++) {
                ret *= j;
            }
            sum += ret;
        }
        System.out.println(sum);
    }



    public static void main19(String[] args) {
        int sum = 0;
        for (int i = 0; i < 100; i++) {
            sum += i;
        }
        System.out.println(sum);
    }


    public static void main18(String[] args) {
        int i = 1;
        while (i <= 100) {
            if (i % 12 == 0) {
                System.out.print(i + " ");
                i++;
                continue;
            }
            i++;
        }
    }

    public static void main17(String[] args) {
        int i = 1;
        while (i <= 100) {
            if (i % 12 != 0) {
                i++;
                continue;
            }
            System.out.print(i + " ");
            i++;
        }
    }


    public static void main16(String[] args) {
        int i = 1;
        while (i <= 100) {
            if (i % 3 == 0 && i % 4 == 0) {
                System.out.println(i + " ");
                i++;
                continue;
            }
            i++;
        }
    }



    public static void main15(String[] args) {
        int i = 100;
        while (i <= 200) {
            if (i % 3 == 0) {
                System.out.println(i);
                i++;
                continue;
            }
                i++;
        }
    }


    public static void main14(String[] args) {
        int j = 1;
        int sum = 0;
        while ( j <= 5 ) {
            int i = 1;
            int ret =1;
            while ( i <= j ) {
                ret *= i;
                i++;
            }
            sum += ret;
            j++;
        }
        System.out.println(sum);
    }


    public static void main13(String[] args) {
        //5 的阶乘：1×2×3×4×5
        int a = 1;
        int sum = 1;
        while (a <= 5) {
            sum *= a;
            a++;
        }
        System.out.println(sum);
    }


    public static void main12(String[] args) {
        int a = 1;
        int sum = 0;
        while (a <= 100) {
            sum += a;
            a++;
        }
        System.out.println(sum);
    }


    public static void main11(String[] args) {
        int day = 2;
        switch(day) {
            case 1:
                System.out.println("星期⼀");
                break;
            case 2:
                System.out.println("星期⼆");
                break;
            case 3:
                System.out.println("星期三");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
                System.out.println("星期六");
                break;
            case 7:
                System.out.println("星期⽇");
                break;
            default:
                System.out.println("输⼊有误");
                break;
        }
    }


    public static void main10(String[] args) {
        int year = 2000;
        if (year % 10 == 0) {
            // 判定世纪闰年
            if (year % 400 == 0) {
                System.out.println("是闰年");
            } else {
                System.out.println("不是闰年");
            }
        } else {
        // 普通闰年
            if (year % 4 == 0) {
                System.out.println("是闰年");
            } else {
                System.out.println("不是闰年");
            }
        }
    }


    public static void main9(String[] args) {
        int num = 0;
        if (num > 0){
            System.out.println("正数");
        } else if (num < 0) {
            System.out.println("负数");
        }else {
            System.out.println("为0");
        }
    }


    public static void main8(String[] args) {
        int num = 97;
        if (num % 2 == 0)
        {
            System.out.println("是偶数");
        }else {
            System.out.println("是奇数");
        }
    }


    public static void main7(String[] args) {
        int a=100;
        if (a >= 90 && a <= 100) {
            System.out.println("成绩为优秀");
        }
        else if (a >= 80 && a <= 90) {
            System.out.println("良好");
        }
        else if (a >= 70 && a <= 80) {
            System.out.println("中等");
        }
        else if (a >= 60 && a <= 70) {
            System.out.println("及格");
        }
        else if (a >= 60 && a <= 0) {
            System.out.println("不及格");
        }
        else {
            System.out.println("数据错误");
        }
    }


    public static void main6(String[] args) {
        System.out.println(10 > 20 && 10 / 0 == 0);
        System.out.println(10 < 20 || 10 / 0 == 0);

        //● 对于&&，如果左侧表达式值为false，则表达式结果一定是false，无需计算右侧表达式
        //● 对于||，如果左侧表达式值为true，则表达式结果一定是true，无需计算右侧表达式
//        System.out.println(10 < 20 && 10 / 0 == 0);
//        System.out.println(10 > 20 || 10 / 0 == 0);


        System.out.println("======按位异或======");
        int a = 0x1;
        int b = 0x2;
        System.out.printf("%x\n", a ^ b);
    }



    public static void main5(String[] args) {
        int a = 10;
        int b = 20;
        // 注意：在Java中 = 表⽰赋值，要与数学中的含义区分
        // 在Java中 == 表⽰相等
        System.out.println(a == b); // false
        System.out.println(a != b); // true
        System.out.println(a < b); // true
        System.out.println(a > b); // false
        System.out.println(a <= b); // true
        System.out.println(a >= b); // false
    }




    public static void main4(String[] args) {
        System.out.println("=======增量运算符=======");
        int a = 1;
        a += 2; // 相当于 a = a + 2
        System.out.println(a); // 输出3

        a -= 1; // 相当于 a = a - 1
        System.out.println(a); // 输出2

        a *= 3; // 相当于 a = a * 3
        System.out.println(a); // 输出6

        a /= 3; // 相当于 a = a / 3
        System.out.println(a); // 输出2

        a %= 3; // 相当于 a = a % 3
        System.out.println(a); // 输出2
    }


    public static void main3(String[] args) {
        int a=10;
        String b = String.valueOf(a);
        System.out.println(a);
        System.out.println(b);


        String str = "100";
        int num = Integer.parseInt(str);
        int num1 = Integer.valueOf(str);
        System.out.println(num);
        System.out.println(num1);

    }



    public static void main2(String[] args) {
        System.out.println("=======类型转换=======");
        int a = 10;
        long b = a;
        System.out.println(a);
        System.out.println(b);


        System.out.println("=======字符串类型=======");
        String s1 = "hello";
        String s2 = "world";
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s1+s2);	// s1+s2表示：将s1和s2进行拼接

        int a1 = 10;
        System.out.println("a1 = " + a1);  //a1 = 10
        int a2 = 20;
        System.out.println("a2 = " + a2);  //a2 = 20

        System.out.println("a1 + a2 = " + a1+a2);   //a1 + a2 = 1020
        System.out.println("a1 + a2 = " + (a1+a2)); //a1 + a2 = 30


        int num = 10;
        //方法1
        String str1 = num + " ";
        System.out.println("str1 = " + str1);   //str1 = 10
        //方法2
        String str2 = String.valueOf(num);
        System.out.println("str2 = " + str2);   //str2 = 10

    }



    public static void main1( String[ ] args ) {
        System.out.println( "Hello World!" );

        int a = 1;
        System.out.println(a);

        int b = 1;
        System.out.println(b);

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);

        long a1 = 1L;
        System.out.println(a1);

        System.out.println(Long.MAX_VALUE);
        System.out.println(Long.MIN_VALUE);


        System.out.println("=========双精度浮点型=========");
        double d = 3.14;
        System.out.println(d);

        int a2 = 1;
        int b2 = 2;
        System.out.println(a2 / b2);   //因为是int整型，所以输出结果也是整型，向下取整

        double a3 = 1.0;
        double b3 = 2.0;
        System.out.println(a3 / b3);    //输出0.5

        double num = 1.1;
        System.out.println(num * num) ; // 输出1.21吗?


        System.out.println("=========单精度浮点型=========");
        float f = 3.14f;
        System.out.println(f);


        System.out.println("=========字符型=========");
        char c = 'a';
        System.out.println(c);

        System.out.println(Character.MAX_VALUE);
        System.out.println(Character.MIN_VALUE);
    }
}
