package com.loose.coupling.com.paymentProcessing.coupling;

public class CreditCard implements PaymentService{

    public String paymentProcess(){
        return "Payment processed using Credit Card";
    }
}
