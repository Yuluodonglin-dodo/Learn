package LoopFor;/* 有一组特殊的数字，从第三项开始，每一项都是前两项的数字和，请问第n项的数字是多少？
        - 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89...
0 1 1
a b c
  1 1 2
  a b c
    1 2 3
    a b c*/

import java.util.Scanner;
public class LoopTest2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("输入要查询的项数");
        int terms=sc.nextInt();

        int a=0;
        int b=1;
        int c=a+b;

        for (int i = 3; i <=terms; i++) {
            c=a+b;
            a=b;
            b=c;
        }
        System.out.println(c);
    }

}
