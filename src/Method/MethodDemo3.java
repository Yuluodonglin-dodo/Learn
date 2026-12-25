package Method;

public class MethodDemo3 {
    static void main() {
        int[] arr={1,2,3,4,5,6};
        printArr(arr);
    }
    //定义方法遍历数组
    //没有返回值，返回值类型为void
    public static void printArr(int [] arr) {
        System.out.print("{");
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]==arr.length){
                System.out.print(arr[i]);
            }
            else{
                System.out.print(arr[i]+",");
            }
        }
        System.out.println("}");
    }

}
