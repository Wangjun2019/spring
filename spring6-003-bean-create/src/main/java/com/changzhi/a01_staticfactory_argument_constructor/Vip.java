package com.changzhi.a01_staticfactory_argument_constructor;

public class Vip {
    // 私有无参构造！外部不能new
    private Vip(){
        System.out.println("无参Vip对象创建成功");
    }


    /**
     * Spring不再调用你的无参构造器。
     * 改为调用你写好的`static`静态方法；
     * **由你自己在静态方法内部调用有参构造去 new 对象**，成品对象返回给 Spring 放进容器。
     */
    //【静态工厂方法】 负责生产Vip对象
    public static Vip xyz(){
        // 这里可以写任意前置业务逻辑
        System.out.println("执行对象创建前的自定义逻辑");
        return new Vip();
    }
}

