package com.changzhi.spring.bean3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class User2 {
    private String name;
    private int age;

    public User2(@Value("王五") String name, @Value("60") int age) {
        this.name = name;
        this.age = age;
    }
}
