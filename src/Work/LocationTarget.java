package Work;

import java.util.Arrays;
import java.util.Scanner;
public class LocationTarget {
    /*给定一个递增有序数组和一个目标值，在数组中找到目标值，打印其索引
    如果目标值不存在，则打印应插入位置
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("请输入数组的长度：");
        int n= sc.nextInt();

        int[]arr=new int[n];

        System.out.print("请输入"+n+"个整数：");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("原数组为：");
        for (int i = 0; i <arr.length; i++) {
            System.out.print(+arr[i]+"\t");
        }
        System.out.println();

        System.out.println("原数组为："+Arrays.toString(arr));//导入数组包过后的便捷写法

        Arrays.sort(arr);//数组排序  [1,arr.length+1)左闭右开

        System.out.println("排序后的数组为：");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+"\t");
        }
        System.out.println();


        System.out.print("请输入目标值：");
        int targets= sc.nextInt();
        sc.close();

        int left=0;
        int right=arr.length-1;

        /*
        直接比大小：
        遍历数组完成后，
        if(arr[i]>targets){
        return i
        }
        若是所有元素都比targets小
        则说明应该插在数组最后
         */
        //二分查找法
        while(left<=right){
            int mid=left+(right-left)/2;

            if(arr[mid]==targets){
                System.out.println(mid);
                break;
            } else if (arr[mid]<targets) {
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        System.out.println("插入位置为:"+left);

    }
}
