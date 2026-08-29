package com.changzhi.spring01_setter.controller;


import com.changzhi.spring01_setter.service.UserService;

public class UserController {

    // private UserService userService = new UserServiceImpl();

//    private UserService userService;
    private UserService abc;

    // 为userService提供一个setter方法
    public void setUserService(UserService userService) {
//        this.userService = userService;
        this.abc = userService;
    }

    public void saveUser() {
        System.out.println("UserController saveUser begin");
        // controller调用service
//        userService.save();
        abc.save();
        System.out.println("UserController saveUser over");
    }
}