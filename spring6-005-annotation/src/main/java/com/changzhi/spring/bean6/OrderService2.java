package com.changzhi.spring.bean6;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService2 {
    private final PaymentService paymentService;

    public OrderService2(@Qualifier("aliPaymentService") PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void createOrder(double amount) {
        System.out.println("创建订单...");
        paymentService.pay(amount);
    }
}