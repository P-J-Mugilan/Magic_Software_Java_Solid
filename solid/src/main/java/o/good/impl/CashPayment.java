package o.good.impl;

import o.good.Payment;

public class CashPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("cash pay");
    }
}
