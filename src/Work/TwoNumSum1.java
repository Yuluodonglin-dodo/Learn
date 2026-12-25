package Work;

public class TwoNumSum1 {
    public static void main(String[] args) {
        int [] arr ={2,20,4,6,10,14,24,3,21,18,22};
        int targets=24;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]+arr[j]==targets){
                    System.out.println(arr[i]+","+arr[j]);
                    break;
                }

            }

        }
    }
}
