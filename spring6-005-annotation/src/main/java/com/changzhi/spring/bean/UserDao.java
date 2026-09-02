package com.changzhi.spring.bean;

import org.springframework.stereotype.Repository;

//@Repository(value = "userDaoBean")
@Repository
public class UserDao {
    void insert(){
        System.out.println("保存用户信息");
    }
}
