package Array;
//二路归并思想
public class CombineArray {
    public static void main(String[] args) {
        int []arr1={1,3,5,7,9};
        int []arr2={2,4,6,8,10};

        double number=findMedianSortedArrays(arr1,arr2);
        System.out.println(number);
        }

    public static double findMedianSortedArrays(int[] arr1,int[] arr2) {
        int []arr3=new int[arr1.length+arr2.length];
        //1.不管顺序全部放入大数组中，放入后再排序
        //2.添加的过程中，保证顺序
        //前提：两数组为正序
        int index1 =0;
        int index2 =0;

        for (int i = 0; i <arr3.length; i++) {
            //需要考虑两个数组的长度
            if(index1==arr1.length){
                arr3[i]=arr2[index2];
                index2++;
                continue;
            }
            if(index2==arr2.length){
                arr3[i]=arr1[index1];
                index1++;
                continue;
            }
            if(arr1[index1]<arr2[index2]){
                arr3[i]=arr1[index1];
                index1++;
            }else{
                arr3[i]=arr2[index2];
                index2++;
            }

        }
        //求中位数,要考虑奇偶
        if(arr3.length%2==0){
            int num1=arr3[arr3.length/2];
            int num2=arr3[arr3.length/2-1];
            return (num1+num2)/2.0;
        }else{
            double mid=arr3[arr3.length/2];
            return mid;

        }



        }
    }


