package com.changzhi.a04_instancefactory_argument_constructor;

// 微信支付
public class WeChatPay implements PaymentService {
    @Override
    public void pay() {
        System.out.println(">>> 正在调用【微信支付】接口...");
    }
}
