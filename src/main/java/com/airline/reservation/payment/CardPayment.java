package com.airline.reservation.payment;

public class CardPayment implements PaymentMethod {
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
        return "Card";
    }
}
