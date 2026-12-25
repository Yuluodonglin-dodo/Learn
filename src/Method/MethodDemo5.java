package Method;
//比较两个长方形面积大小
public class MethodDemo5 {
    static void main() {
        double area1=getArea(6.5,8.6);
        double area2=getArea(7.5,9.666);

        if(area1>area2){
            System.out.println("第一个更大");
        }else if(area1<area2){
            System.out.println("第二个更大");
        }else{
            System.out.println("两个一样大");
        }
    }

    //定义长方形面积方法
    public static double getArea(double len,double width){
        return len*width;
    }
}
