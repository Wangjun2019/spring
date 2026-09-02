package com.changzhi.spring.bean6;

import org.springframework.stereotype.Component;

@Component("wxPaymentService")
public class WxPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("使用微信支付：" + amount + " 元");
    }
}