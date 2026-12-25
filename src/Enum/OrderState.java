package Enum;

public enum OrderState {
    //这个类所有对象
    PAYMENT_PENDING("待支付"),
    PROCESSING("处理中"),
    SHIPPED("已发货"),
    OUT_FOR_DELIVERYOrderState("配送中"),
    DELIVERED("已送达"),
    CANCELLED("已取消");

    private String name;

    private OrderState(){

    }
    private OrderState(String name){
        System.out.println("执行"+name);
        this.name=name;
    }

    public String getName() {
        return name;
    }



}
