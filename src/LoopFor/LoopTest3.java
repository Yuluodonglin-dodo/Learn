package LoopFor;

import java.util.Scanner;
public class LoopTest3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入项数:");
        int n= sc.nextInt();

        int sum=0;
        for (int i = 1; i <=n; i++) {
            if(i%2==0){
                sum=sum-i;//偶数
                System.out.print("\t偶数为："+i );
            }else{
                sum=sum+i;//奇数
                System.out.print("\t奇数为:"+-i );
            }


        }
        System.out.println("前n项和为："+sum);


    }
}
