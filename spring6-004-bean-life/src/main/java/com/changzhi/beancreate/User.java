package com.changzhi.beancreate;

public class User {

    private String name;

    public User() {
        System.out.println("1.无参数构造方法执行：实例化Bean，Bean=" + this);
    }

    public void setName(String name) {
        this.name = name;
        // 和property标签，对上了
        System.out.println("2.Bean属性赋值，给name属性赋值：" + name);
    }

    public void init(){
        System.out.println("3.初始化Bean");
    }

    public void destroy(){
        System.out.println("5.销毁Bean");
    }
}

