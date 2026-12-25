package ToolClassTest;

public class Test {
    public static void main(String[] args) {
        int arr[] = {10, 20, 50, 34, 100};
        ArrayUtil.printarr(arr);

        int[] arr2 = {44, 68, 98, 23};
        double avg = ArrayUtil.getAverage(arr2);
        System.out.println("平均数为:" + avg);

    }
}
