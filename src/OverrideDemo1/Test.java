package OverrideDemo1;

import java.math.BigDecimal;

public class Test {
    public static void main(String[] args) {
        phone p=new phone();
        p.name="huawei";
        p.price=6999;
        double payment= p.payment();
        System.out.println(payment);

        Laptop lp=new Laptop();
        lp.name="Lenovo";
        lp.price=19999;
        double payment2= lp.payment();
        System.out.println(payment2);

        Pad pa=new Pad();
        pa.name="apple";
        pa.price=8888;
        double payment3=pa.payment();
        System.out.println(payment3);
    }
}
