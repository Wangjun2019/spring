package com.changzhi.a03_instancefactory_no_argument_constructor;

public class PaymentFactory {

    // 模拟工厂内部持有一个状态（比如默认渠道）
    private String defaultChannel = "WECHAT";

    // 实例工厂方法：根据内部状态决定返回哪个对象
    public PaymentService createPayment() {
        System.out.println(">>> 实例工厂被调用，当前默认渠道: " + defaultChannel);
        if ("ALI".equals(defaultChannel)) {
            return new AliPay();
        }else{
            return new WeChatPay();
        }
    }
}