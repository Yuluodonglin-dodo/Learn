package ToolClassTest;

public class ArrayUtil {
    //私有化构造方法，不让外界创造对象
    private ArrayUtil(){}

    public static void printarr(int[] arr){
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if(i==arr.length-1){
                System.out.println(arr[i]+"]");
            }else{
                System.out.print(arr[i]+",");
            }
            
        }
    }

    public static double getAverage(int[] arr){
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
        }
        return sum*1.0/arr.length;

    }
}
