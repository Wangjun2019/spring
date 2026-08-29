package com.changzhi.spring01_setter.service.impl;

import com.changzhi.spring01_setter.dao.UserDao;
import com.changzhi.spring01_setter.service.UserService;

public class UserServiceImpl implements UserService {
    // 以前违背OCP，违背DIP
    //private UserDao userDao = new UserDaoImpl();

    private UserDao userDao ;

    // userDao提供一个setter方法
    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void save() {
        System.out.println("UserService save begin");
        // service调用dao
        userDao.insert();
        System.out.println("UserService save over");
    }
}
