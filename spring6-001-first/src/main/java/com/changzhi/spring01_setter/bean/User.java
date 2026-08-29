package com.changzhi.spring01_setter.bean;

public class User {
    // 通过测试得知：创建对象时确实调用了无参数构造方法。
    // 如果我把无参构造器删了，会报错：
    /* org.springframework.beans.factory.BeanCreationException:
     Error creating bean with name 'userBean' defined in class path resource
     [beans.xml]: Failed to instantiate [com.changzhi.spring.bean.User]: No default constructor found
    */
    public User() {
        System.out.println("User的无参数构造方法执行");
    }
    public User(String name){
        System.out.println("User的有参数构造方法执行");
    }

    // 通过反射拿到全类名
}
