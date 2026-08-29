package com.changzhi.spring02_constructor;

public class Manager {
    // 上级经理类
    private Manager() {
        System.out.println(">>> [Spring容器]正在实例化Manager对象...");
    }

    // 重写 toString，方便查看对象地址和内容
    @Override
    public String toString() {
        return "Manager{地址值=" + getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(this)) + "}";
    }
}
