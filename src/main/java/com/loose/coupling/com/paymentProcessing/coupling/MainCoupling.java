package com.loose.coupling.com.paymentProcessing.coupling;

public class MainCoupling {
    public static void main(String[] args){
        PaymentService payWithGooglePay = new GooglePay();
        PaymentManager paymentManager = new PaymentManager(payWithGooglePay);
        System.out.println(paymentManager.getPayment());


        PaymentService creditCardPay = new CreditCard();
        PaymentManager paymentManagerCreditCard = new PaymentManager(creditCardPay);
        System.out.println(paymentManagerCreditCard .getPayment());
    }

}
