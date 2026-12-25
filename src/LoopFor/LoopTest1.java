package LoopFor;

import java.util.Scanner;
public class LoopTest1 {
    //键盘录入两个数字，表示范围
    //统计这个范围
    //能被3和5整除的数字
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入第一个数字:");
        int a=sc.nextInt();
        System.out.println("请输入第二个数字:");
        int b=sc.nextInt();

        int max=a>b?a:b;
        int min=a<b?a:b;

        int count=0;
        for(int i=min;i<=max;i++){
            if(i%3==0 && i%5==0){
                count++;
                System.out.println(i);
            }

        }
        if(count==0){
            System.out.println("没有能被共同整除的数字");
        }else{
            System.out.println("在min-max之间一共有"+count+"个数字能被3和5整除");
        }

    }

}
