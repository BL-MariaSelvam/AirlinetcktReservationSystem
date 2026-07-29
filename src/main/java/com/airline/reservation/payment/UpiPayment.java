package com.airline.reservation.payment;

public class UpiPayment implements PaymentMethod {
    @Override
    public boolean process(double amount) {
        return amount > 0;
    }

    @Override
    public boolean validate() {
        return true;
    }

    @Override
    public String getName() {
        return "UPI";
    }
}
