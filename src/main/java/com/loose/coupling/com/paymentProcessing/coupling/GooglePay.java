package com.loose.coupling.com.paymentProcessing.coupling;

public class GooglePay implements PaymentService{

    public String paymentProcess(){
        return "Payment processed using Google Pay";
    }
}
