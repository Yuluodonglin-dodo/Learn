package Work;
/*统计个数
学校选举学生会主席，有五个候选人
全校1000名同学参与投票（每人一票，可以弃权，或者选1-5号）
投票使用Random模拟：0代表弃权，1-5表示给对应的候选人投票

要求1：统计每个候选人的得票数和得票率，找到得票最多的候选人
要求2：统计弃票数和弃票率
 */
import java.util.Random;
public class Count {
    static void main(String[] args) {
        int[] arr=new int[6];
        Random random=new Random();
        for(int i=0;i<1000;i++){
            int r= random.nextInt(6);
            arr[r]++;
    }
        int sum=0;
        for (int i = 1; i <arr.length; i++) {
            System.out.println("第"+i+"个人的投票数为"+arr[i]+"，得票率是："+arr[i]*1.0/10+"%");
        }
        int max=arr[1];
        for (int i = 2; i < arr.length; i++) {
            if(max<arr[i]){
                max=arr[i];
            }
        }
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]==max){
                System.out.println("第"+i+"个候选人的票数最多：共"+max+"票");
            }

        }
        System.out.println("弃票数为:"+arr[0]);


    }
}
