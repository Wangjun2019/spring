package com.changzhi.spring01_setter.dao.impl;

import com.changzhi.spring01_setter.dao.UserDao;

public class UserDaoImpl2 implements UserDao {
    @Override
    public void insert() {
        System.out.println("保存用户信息2");
    }
}