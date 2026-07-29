package com.airline.reservation.payment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PaymentMethodTest {
    @Test
    void paymentMethodsProcessValidAmount() {
        PaymentMethod upi = new UpiPayment();
        PaymentMethod card = new CardPayment();

        assertTrue(upi.process(100));
        assertTrue(card.process(100));
        assertTrue(upi.validate());
        assertTrue(card.validate());
    }
}
