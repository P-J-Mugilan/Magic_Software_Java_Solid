package o.good.impl;

import o.good.Payment;

public class CardPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("card pay");
    }
}
