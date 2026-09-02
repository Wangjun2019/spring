package com.changzhi.spring.bean6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    @Qualifier("wxPaymentService") // 明确告诉 Spring：我要注入的是微信支付服务
    private PaymentService paymentService;
    // Spring就会跳过支付宝的实现，精准地将WxPaymentService注入到paymentService 量中。

    public void createOrder(double amount) {
        System.out.println("创建订单...");
        paymentService.pay(amount);
    }
}