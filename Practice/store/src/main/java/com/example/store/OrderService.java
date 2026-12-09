package com.example.store;

public class OrderService {
    private PaymentService paymentService;
    public OrderService(PaymentService paymentService){
       this.paymentService = paymentService;
   }
   public void setPaymentService(PaymentService paymentService){
        this.paymentService = paymentService;
    }
    public void placeOrder() {
        var paymentService = new PaymentService();
        paymentService.processPayment(10);
    }
}
