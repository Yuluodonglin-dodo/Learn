package Work;
import java.util.Scanner;
public class Work1 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("请输入评委数量：");
        int a= sc.nextInt();
        int[] arr=new int[a];

        for (int i = 0; i <arr.length; ) {
            System.out.print("请输入第"+(i+1)+"个评委的打分：");
            int n=sc.nextInt();

            if(n>=0 && n<=100){
                arr[i]=n;
                i++;
            }else{
                System.out.println("录入不成功，请重新输入");
            }
        }
        sc.close();

        int max=getMax(arr);
        int min=getMin(arr);
        int Sum=getsum(arr);
        double avg=(Sum-max-min)*1.0/(arr.length-2);
        System.out.println("===================================");
        System.out.println("去掉的最高分是："+max);
        System.out.println("去掉的最低分是："+min);
        System.out.println("五位评委的总分为："+Sum);
        System.out.println("去掉一个最低分和一个最高分后的均分为："+avg);
        System.out.println("===================================");
    }

    public static int getMax(int[] arr){
        int max=arr[0];
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
        }
            }
            return max;
        }

        public static int getMin(int[] arr){
        int min=arr[0];
            for (int i = 0; i <arr.length; i++) {
                if(arr[i]<min){
                    min=arr[i];
                }
            }
            return min;
    }

    public static int getsum(int[] arr){
        int Sum=0;
        for (int i = 0; i <arr.length; i++) {
            Sum+=arr[i];
        }
        return Sum;
    }
}
