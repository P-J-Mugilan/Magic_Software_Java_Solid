package o.good.impl;

import o.good.Payment;

public class UPIPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("upi pay");
    }
}
