package com.changzhi.spring.bean3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component  // 将User纳入IoC容器的管理，它是一个Bean了
public class User {
    // 注解直接使用在Field上，底层会直接通过反射机制中的Field完成赋值，不走setter方法
    @Value(value = "张三")   // value可以省略
    private String name;

    @Value(value = "20")
    private int age;

    // 注解也可以出现在方法上，spring会自动调用该方法来给属性赋值
    // 方法名不一定非要是setName，随便都行
    @Value("李四")
    public void A(String name) {
        this.name = name;
    }

    @Value("30")
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

