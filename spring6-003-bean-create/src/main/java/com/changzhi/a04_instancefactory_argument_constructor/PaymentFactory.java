package com.changzhi.a04_instancefactory_argument_constructor;

public class PaymentFactory {

    // 工厂内部持有一个属性
    private final String channel;

    // 【关键点1】：通过构造器接收外部传入的参数
    public PaymentFactory(String channel) {
        this.channel = channel;
        System.out.println(">>> 工厂实例化成功，传入的渠道参数为: " + channel);
    }

    // 【关键点2】：根据构造器传入的参数，决定返回哪个对象
    public PaymentService createPayment() {
        System.out.println(">>> 实例工厂正在根据参数创建对象...");
        if ("ALI".equalsIgnoreCase(channel)) {
            return new AliPay();
        } else if ("WECHAT".equalsIgnoreCase(channel)) {
            return new WeChatPay();
        }
        throw new IllegalArgumentException("不支持的支付渠道: " + channel);
    }
}