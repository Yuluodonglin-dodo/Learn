package OverrideDemo1;

import java.math.BigDecimal;

public class phone extends SmartDevices{
    @Override
    public double payment() {
        double payment=super.payment();
        payment=payment*0.9;
        return payment;
    }
}
