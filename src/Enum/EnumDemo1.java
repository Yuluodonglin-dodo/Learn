package Enum;

public class EnumDemo1 {
    static void main(String[] args) {
        /*
        电商项目中，订单状态只有六种
        待支付：PAYMENT_PENDING
        处理中：PROCESSING
        已发货：SHIPPED
        配送中：OUT_FOR_DELIVERY
        已送达：DELIVERED
        已取消：CANCELLED
         */
        //获取枚举对象
        OrderState o1=OrderState.PAYMENT_PENDING;
        System.out.println(o1.getName());
        OrderState o2=OrderState.PROCESSING;
        System.out.println(o2.getName());
        OrderState o3=OrderState.SHIPPED;
        OrderState o4=OrderState.OUT_FOR_DELIVERYOrderState;
        OrderState o5=OrderState.DELIVERED;
        OrderState o6=OrderState.CANCELLED;
        //匹配
        switch(o1){
            case PAYMENT_PENDING -> System.out.println("待支付状态");
            case PROCESSING -> System.out.println("处理中");
            case SHIPPED -> System.out.println("已发货");
            case OUT_FOR_DELIVERYOrderState -> System.out.println("配送中");
            case DELIVERED -> System.out.println("已送达");
            case CANCELLED -> System.out.println("已取消");
        }

    }
}
