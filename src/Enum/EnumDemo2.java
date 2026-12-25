package Enum;

public class EnumDemo2 {
    static void main(String[] args) {
        /*
        1.每一个枚举项都是该枚举类的对象
        2.枚举项在底层其实就是常量，默认用public static final 修饰
        3.枚举类的第一行必须是枚举项，枚举项之间用逗号隔开，分开作为结尾
        4.枚举类的构造方法必须是private修饰，不让外界创造本类的对象
        5.编译器会给枚举类新增两个默认存在的方法：values(),valueof()
        values()表示获取所有枚举项
        valueof()获得特定枚举项
         */
        OrderState o1 = OrderState.PROCESSING;
        System.out.println(o1.getName());

        OrderState[] arr=OrderState.values();
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        OrderState shipped=OrderState.valueOf("DELIVERED");
        System.out.println(shipped);
    }
}
