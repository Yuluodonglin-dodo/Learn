package Method;
//方法重载
public class MethodDemo6 {
    static void main() {
        int a=10;
        int b=99;
        System.out.println(getSum(a,b));
    }
    /*
    java 会优先调用两个数据类型都相匹配的方法
    如果不存在java会调用隐式转换去匹配最优方法
    但是匹配最优方法时 两种数据都要进行转换 所以二三两种方法会不可调用
     */
    public static double getSum(int a,int b){
        return a+b;
    }
    public static double getSum(int a,double b){
        return a+b;
    }
    public static double getSum(double a,int b){
        return a+b;
    }
    public static double getSum(double a,double b){
        return a+b;
    }
}

