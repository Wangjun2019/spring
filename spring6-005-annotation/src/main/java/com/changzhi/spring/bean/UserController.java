package com.changzhi.spring.bean;

import org.springframework.stereotype.Controller;

//@Controller(value = "userControllerBean")
@Controller
public class UserController {
    private UserService userService;

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public void saveUser(){
        userService.save();
    }
}
