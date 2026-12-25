package Array;

public class ArrayDemo6 {
    /*定义一个递增有序数组，去除其中重复元素
    快慢指针/双指针:慢指针是数据存入的位置，快指针找不重复的数据
    若是快慢指针相等则舍弃快指针的数据，不相等时快指针的数据存入慢指针的位置,慢指针先自增再存入
    ^^,慢与快*/
    public static void main(String[] args) {
        int []arr={1,1,3,3,3,3,6,6,6,6,6,6,7,7,7,7,7,7,7,7};
        int slow=0;//慢指针
        int fast=1;//快指针

        while(fast<arr.length){
            if(arr[slow]==arr[fast]){
                fast++;

            }else{
                slow++;
                arr[slow]=arr[fast];
                fast++;
            }
        }
        for (int i = 0; i <=slow; i++) {
            System.out.println(arr[i]+"\t");
        }
        System.out.println();



    }
}
