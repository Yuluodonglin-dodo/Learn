package Array;

import java.util.Random;
public class ArrayDemo5 {
    //要求：获取从10个1-100之间的随机数并存入数组之中要求保证数据是唯一的
    public static void main(String[] args) {
        int count=0;
        Random r=new Random();
        int []arr1=new int[10];
        for (int i = 0; i <arr1.length; ) {
            int RandomNumber=r.nextInt(100)+1;
            for(int j=0;j<arr1.length;j++){
                if(RandomNumber==arr1[j]){
                    count++;
                    break;//跳出内循环
                }
            }
            if(count==0){
                arr1[i]=RandomNumber;
                i++;//当随机数不重复索引i才自增 否则将会填入默认值0
        }
            }
        for (int i = 0; i <arr1.length; i++) {
            System.out.print(arr1[i]+"\t");

        }
        System.out.println();
        }

    }

