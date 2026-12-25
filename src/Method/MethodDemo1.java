package Method;

public class MethodDemo1 {
    //定义格式
    public static int getSum(int a,int b){
        int sum=a+b;
        return sum;
    }
    /*调用格式
    方法名（参数1，参数2...）

     */
    public static void main(String[] args) {
        int add=getSum(10,20);
        System.out.println(add);
        System.out.println(getSum(10,20));


    }
}
