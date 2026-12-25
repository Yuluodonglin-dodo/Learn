package Array;

import java.util.Random;

public class ArrayDemo4 {
    public static void main(String[] args) {
        //打乱数组中元素位置
        Random r=new Random();
        int arr[]={1,4,6,7,3,5,4444,43,};

        int temp=0;
        for (int i = 0; i < arr.length; i++) {
            int RandomIndex=r.nextInt(arr.length);
            temp=arr[i];
            arr[i]=arr[RandomIndex];
            arr[RandomIndex]=temp;
        }
        for (int i = 0; i <arr.length ; i++) {
            System.out.println(arr[i] +"\t");
        }

    }
}
