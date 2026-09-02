package com.changzhi.spring.bean6;

import org.springframework.stereotype.Component;

@Component("aliPaymentService")
public class AliPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("使用支付宝支付：" + amount + " 元");
    }
}

