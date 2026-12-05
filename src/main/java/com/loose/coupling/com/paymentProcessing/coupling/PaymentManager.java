package com.loose.coupling.com.paymentProcessing.coupling;

public class PaymentManager {

    private final PaymentService paymentService;

    public PaymentManager(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public String getPayment() {
        return paymentService.paymentProcess();
    }
}
