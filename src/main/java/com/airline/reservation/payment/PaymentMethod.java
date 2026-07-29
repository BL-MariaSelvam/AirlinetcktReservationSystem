package com.airline.reservation.payment;

public interface PaymentMethod {
    boolean process(double amount);
    boolean validate();
    String getName();
}
