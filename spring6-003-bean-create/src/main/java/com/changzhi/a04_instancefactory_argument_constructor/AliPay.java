package com.changzhi.a04_instancefactory_argument_constructor;

// 支付宝支付
public class AliPay implements PaymentService {
    @Override
    public void pay() {
        System.out.println(">>> 正在调用【支付宝支付】接口...");
    }
}
